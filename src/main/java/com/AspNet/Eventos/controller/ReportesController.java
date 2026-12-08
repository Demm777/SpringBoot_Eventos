package com.AspNet.Eventos.controller;

import com.AspNet.Eventos.dto.EquipoDetalleDTO;
import com.AspNet.Eventos.dto.TorneoEquiposReporteDTO;
import com.AspNet.Eventos.model.Equipo;
import com.AspNet.Eventos.model.Torneo;
import com.AspNet.Eventos.service.Interface.IEquipoService;
import com.AspNet.Eventos.service.Interface.IMunicipioService;
import com.AspNet.Eventos.service.Interface.ITorneoService;
import com.AspNet.Eventos.util.ExportadorReportes;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/reportes")
public class ReportesController {

    private final ITorneoService torneoService;
    private final IEquipoService equipoService;
    private final IMunicipioService municipioService;

    public ReportesController(ITorneoService torneoService,
                              IEquipoService equipoService,
                              IMunicipioService municipioService) {
        this.torneoService = torneoService;
        this.equipoService = equipoService;
        this.municipioService = municipioService;
    }

    @GetMapping
    public String verFormularioReportes(Model model) {
        cargarCombosFiltros(model);
        return "reportes";
    }

    @PostMapping
    public String generarReporte(@RequestParam(required = false, defaultValue = "") String tipoReporte,
                                 @RequestParam(required = false, defaultValue = "pantalla") String formato,
                                 @RequestParam(required = false) Integer idTorneo,
                                 @RequestParam(required = false) Integer idMunicipio,
                                 @RequestParam(required = false) String disciplina,
                                 HttpServletResponse response,
                                 Model model) {
        String tituloReporte = "Reporte de Eventos";
        List<Equipo> listaEquipos = null;
        List<Torneo> listaTorneos = null;
        TorneoEquiposReporteDTO reporteTorneoDTO = null;

        try {
            switch (tipoReporte) {
                case "equipos_por_torneo":
                    if (idTorneo == null) {
                        throw new Exception("Debe seleccionar un Torneo");
                    }
                    reporteTorneoDTO = construirReporteTorneoEquipos(idTorneo);
                    tituloReporte = "Equipos Inscritos - " + reporteTorneoDTO.getNombreTorneo();
                    break;

                case "todos_torneos":
                    listaTorneos = torneoService.listarTorneos();
                    tituloReporte = "Listado General de Torneos (Total: " + (listaTorneos != null ? listaTorneos.size() : 0) + ")";
                    break;

                case "todos_equipos":
                    listaEquipos = equipoService.listarEquipos();
                    tituloReporte = "Listado General de Equipos (Total: " + (listaEquipos != null ? listaEquipos.size() : 0) + ")";
                    break;

                case "equipos_por_disciplina":
                    if (disciplina == null || disciplina.trim().isEmpty()) {
                        throw new Exception("Debe ingresar o seleccionar una disciplina");
                    }
                    String filtroDisc = disciplina.trim().toLowerCase();
                    listaEquipos = equipoService.listarEquipos().stream()
                            .filter(e -> e.getDisciplina() != null && e.getDisciplina().toLowerCase().contains(filtroDisc))
                            .toList();
                    tituloReporte = "Equipos por Disciplina (" + disciplina.trim() + ")";
                    break;

                default:
                    throw new Exception("Seleccione un reporte válido");
            }

            if ("excel".equals(formato)) {
                response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
                response.setHeader("Content-Disposition", "attachment; filename=" + tipoReporte + ".xlsx");

                if ("equipos_por_torneo".equals(tipoReporte)) {
                    ExportadorReportes.exportarTorneoEquiposExcel(reporteTorneoDTO, response.getOutputStream());
                } else if ("todos_torneos".equals(tipoReporte)) {
                    ExportadorReportes.exportarTorneosExcel(listaTorneos, tituloReporte, response.getOutputStream());
                } else {
                    ExportadorReportes.exportarEquiposExcel(listaEquipos, tituloReporte, response.getOutputStream());
                }
                return null;
            }

            if ("pdf".equals(formato)) {
                response.setContentType("application/pdf");
                response.setHeader("Content-Disposition", "attachment; filename=" + tipoReporte + ".pdf");

                if ("equipos_por_torneo".equals(tipoReporte)) {
                    ExportadorReportes.exportarTorneoEquiposPDF(reporteTorneoDTO, response.getOutputStream());
                } else if ("todos_torneos".equals(tipoReporte)) {
                    ExportadorReportes.exportarTorneosPDF(listaTorneos, tituloReporte, response.getOutputStream());
                } else {
                    ExportadorReportes.exportarEquiposPDF(listaEquipos, tituloReporte, response.getOutputStream());
                }
                return null;
            }

        } catch (Exception e) {
            model.addAttribute("mensaje", e.getMessage());
            cargarCombosFiltros(model);
            return "reportes";
        }

        model.addAttribute("tituloReporte", tituloReporte);
        model.addAttribute("reporteTorneoDTO", reporteTorneoDTO);
        model.addAttribute("listaEquipos", listaEquipos);
        model.addAttribute("listaTorneos", listaTorneos);
        return "reporte_resultado";
    }

    private TorneoEquiposReporteDTO construirReporteTorneoEquipos(Integer idTorneo) throws Exception {
        Torneo torneo = torneoService.obtenerTorneo(idTorneo);
        if (torneo == null) {
            throw new Exception("No se encontró el torneo especificado");
        }

        TorneoEquiposReporteDTO dto = new TorneoEquiposReporteDTO();
        dto.setIdTorneo(torneo.getIdTorneo());
        dto.setNombreTorneo(torneo.getNombre());
        dto.setCategoriaTorneo(torneo.getCategoria());
        dto.setMunicipioTorneo(torneo.getMunicipio() != null ? torneo.getMunicipio().getNombre() : "Sin Municipio");

        List<EquipoDetalleDTO> detalleEquipos = new ArrayList<>();
        if (torneo.getEquipos() != null) {
            for (Equipo eq : torneo.getEquipos()) {
                String nombreEntrenador = "Sin Entrenador";
                String celularEntrenador = "N/A";
                if (eq.getEntrenador() != null) {
                    nombreEntrenador = eq.getEntrenador().getNombres() + " " + eq.getEntrenador().getApellidos();
                    celularEntrenador = eq.getEntrenador().getCelular() != null ? eq.getEntrenador().getCelular() : "N/A";
                }
                detalleEquipos.add(new EquipoDetalleDTO(
                        eq.getIdEquipo(),
                        eq.getNombre(),
                        eq.getDisciplina(),
                        eq.getLocalidad(),
                        nombreEntrenador,
                        celularEntrenador
                ));
            }
        }
        dto.setEquiposInscritos(detalleEquipos);
        return dto;
    }

    private void cargarCombosFiltros(Model model) {
        model.addAttribute("listaTorneos", torneoService.listarTorneos());
        model.addAttribute("listaEquipos", equipoService.listarEquipos());
        model.addAttribute("listaMunicipios", municipioService.listarMunicipios());
    }
}