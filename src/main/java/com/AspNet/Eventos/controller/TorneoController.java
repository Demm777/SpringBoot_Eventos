package com.AspNet.Eventos.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.AspNet.Eventos.model.Equipo;
import com.AspNet.Eventos.model.Torneo;
import com.AspNet.Eventos.service.Interface.IEquipoService;
import com.AspNet.Eventos.service.Interface.IMunicipioService;
import com.AspNet.Eventos.service.Interface.ITorneoService;

@Controller
@RequestMapping("/torneos")
public class TorneoController {
    private final ITorneoService torneoService;
    private final IMunicipioService municipioService;
    private final IEquipoService equipoService;

    public TorneoController(ITorneoService torneoService, IMunicipioService municipioService, IEquipoService equipoService) {
        this.torneoService = torneoService;
        this.municipioService = municipioService;
        this.equipoService = equipoService;
    }

    @GetMapping
    public String verFormulario(Model model) {
        model.addAttribute("torneo", new Torneo());
        model.addAttribute("listaMunicipios", municipioService.listarMunicipios());
        model.addAttribute("listaEquipos", equipoService.listarEquipos());
        return "torneos";
    }

    @PostMapping
    public String procesarAccion(@RequestParam(required = false) String accion,
                                 @RequestParam(required = false) String nombre,
                                 @ModelAttribute Torneo torneo,
                                 Model model) {
        String mensaje = "";
        String tipoMensaje = "exito";
        try {
            if ("crear".equals(accion)) {
                torneoService.registrarTorneo(torneo);
                mensaje = "El Torneo '" + torneo.getNombre() + "' ha sido registrado";
                model.addAttribute("torneo", new Torneo());
            } else if ("modificar".equals(accion)) {
                torneoService.modificarTorneo(torneo);
                mensaje = "El Torneo '" + torneo.getNombre() + "' ha sido modificado";
                model.addAttribute("torneo", new Torneo());
            } else if ("eliminar".equals(accion)) {
                torneoService.removerTorneo(torneo.getIdTorneo());
                mensaje = "El Torneo '" + torneo.getNombre() + "' ha sido eliminado";
                model.addAttribute("torneo", new Torneo());
            } else if ("buscar".equals(accion)) {
                Torneo encontrado = torneoService.buscarPorNombre(nombre);
                if (encontrado != null) {
                    model.addAttribute("torneo", encontrado);
                    mensaje = "Torneo encontrado";
                } else {
                    mensaje = "No se encontró un torneo con el nombre: " + nombre;
                    tipoMensaje = "error";
                    model.addAttribute("torneo", torneo);
                }
            } else if ("listar".equals(accion)) {
                List<Torneo> lista = torneoService.listarTorneos();
                model.addAttribute("listaTorneos", lista != null ? lista : List.of());
                return "list/listaTorneos";
            }
        } catch (Exception e) {
            tipoMensaje = "error";
            String errStr = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if (errStr.contains("duplicate")) {
                if (errStr.contains("nombre")) {
                    mensaje = "Error, ya existe un torneo con el nombre '" + torneo.getNombre() + "' ingresado";
                }
            } else {
                mensaje = "Error, " + e.getMessage();
            }
            model.addAttribute("torneo", torneo);
        }
        model.addAttribute("listaMunicipios", municipioService.listarMunicipios());
        model.addAttribute("listaEquipos", equipoService.listarEquipos());
        model.addAttribute("mensaje", mensaje);
        model.addAttribute("tipoMensaje", tipoMensaje);
        return "torneos";
    }

    @GetMapping("/asignar-equipos/{id}")
    public String mostrarAsignarEquipos(@PathVariable Integer id, Model model, RedirectAttributes redirectAttrs) {
        Torneo torneo = torneoService.obtenerTorneo(id);
        if (torneo == null) {
            redirectAttrs.addFlashAttribute("mensaje", "Error, no se encontró el torneo especificado");
            redirectAttrs.addFlashAttribute("tipoMensaje", "error");
            return "redirect:/torneos";
        }

        List<Equipo> todosLosEquipos = equipoService.listarEquipos();
        List<Equipo> listaSeguraEquipos = (todosLosEquipos != null) ? todosLosEquipos : List.of();

        List<Integer> equiposInscritosIds = (torneo.getEquipos() != null)
                ? torneo.getEquipos().stream().map(Equipo::getIdEquipo).toList()
                : List.of();

        model.addAttribute("torneo", torneo);
        model.addAttribute("todosLosEquipos", listaSeguraEquipos);
        model.addAttribute("equiposInscritosIds", equiposInscritosIds);
        return "asignar_equipos";
    }

    @PostMapping("/asignar-equipos/{id}")
    public String guardarAsignacionEquipos(@PathVariable Integer id,
                                          @RequestParam(name = "equiposIds", required = false) List<Integer> equiposIds,
                                          RedirectAttributes redirectAttrs) {
        try {
            Torneo torneo = torneoService.obtenerTorneo(id);
            if (torneo == null) {
                redirectAttrs.addFlashAttribute("mensaje", "Error, no se encontró el torneo especificado");
                redirectAttrs.addFlashAttribute("tipoMensaje", "error");
                return "redirect:/torneos";
            }

            List<Integer> seleccionados = (equiposIds != null) ? equiposIds : List.of();
            List<Equipo> todosLosEquipos = equipoService.listarEquipos();
            if (todosLosEquipos == null) {
                todosLosEquipos = List.of();
            }

            for (Equipo eq : todosLosEquipos) {
                boolean debeEstar = seleccionados.contains(eq.getIdEquipo());
                boolean estaInscrito = eq.getTorneos() != null && eq.getTorneos().stream()
                        .anyMatch(t -> t.getIdTorneo().equals(torneo.getIdTorneo()));

                if (debeEstar && !estaInscrito) {
                    eq.getTorneos().add(torneo);
                    equipoService.modificarEquipo(eq);
                } else if (!debeEstar && estaInscrito) {
                    eq.getTorneos().removeIf(t -> t.getIdTorneo().equals(torneo.getIdTorneo()));
                    equipoService.modificarEquipo(eq);
                }
            }

            redirectAttrs.addFlashAttribute("mensaje", "Equipos actualizados para el torneo '" + torneo.getNombre() + "'");
            redirectAttrs.addFlashAttribute("tipoMensaje", "exito");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("mensaje", "Error al asignar equipos: " + e.getMessage());
            redirectAttrs.addFlashAttribute("tipoMensaje", "error");
        }
        return "redirect:/torneos";
    }
}