package com.AspNet.Eventos.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.AspNet.Eventos.model.Equipo; 
import com.AspNet.Eventos.service.Interface.IEntrenadorService;
import com.AspNet.Eventos.service.Interface.IEquipoService;
import com.AspNet.Eventos.service.Interface.ITorneoService;

@Controller 
@RequestMapping ("/equipos")
public class EquipoController {
    private final IEquipoService equipoService;
    private final IEntrenadorService entrenadorService;
    private final ITorneoService torneoService;

    public EquipoController(IEquipoService equipoService, IEntrenadorService entrenadorService, ITorneoService torneoService) {
        this.equipoService = equipoService;
        this.entrenadorService = entrenadorService;
        this.torneoService = torneoService;
    }

    @GetMapping
    public String verFormulario(Model model) {
        model.addAttribute("equipo", new Equipo());
        model.addAttribute("listaEntrenadores", entrenadorService.listarEntrenadores());
        model.addAttribute("listaTorneos", torneoService.listarTorneos());
        return "equipos";
    }

    @PostMapping 
    public String procesarAccion(@RequestParam (required = false) String accion,
                                 @RequestParam (required = false) String nombre,
                                 @ModelAttribute Equipo equipo,
                                 Model model) {
        String mensaje="";
        String tipoMensaje="exito";
        try {
            if ("crear".equals(accion)) {
                equipoService.registrarEquipo(equipo);
                mensaje="El Equipo '"+equipo.getNombre()+"' ha sido registrado";
                model.addAttribute("equipo", new Equipo());
            }else if("modificar".equals(accion)){
                equipoService.modificarEquipo(equipo);
                mensaje="El Equipo '"+equipo.getNombre()+"' ha sido modificado";
                model.addAttribute("equipo", new Equipo());
            }else if("eliminar".equals(accion)){
                equipoService.removerEquipo(equipo.getIdEquipo());
                mensaje="El Equipo '"+equipo.getNombre()+"' ha sido eliminado";
                model.addAttribute("equipo", new Equipo());
            }else if("buscar".equals(accion)){
                Equipo encontrado = equipoService.buscarPorNombre(nombre);
                if(encontrado != null){
                    model.addAttribute("equipo", encontrado);
                    mensaje="Equipo encontrado";
                }else{
                    mensaje="No se encontró un Equipo con el nombre: "+nombre;
                    tipoMensaje="error";
                    model.addAttribute("equipo", equipo);
                }
            }else if("listar".equals(accion)){
                List<Equipo> lista=equipoService.listarEquipos();
                model.addAttribute("listaEquipos", lista);
                return "list/listaEquipos";
            }
        } catch (Exception e) {
            tipoMensaje="error";
            String errStr = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if(errStr.contains("duplicate")){
                if(errStr.contains("nombre")){
                    mensaje="Error, ya existe un equipo con el nombre '"+equipo.getNombre()+"' ingresado";
                }
            }else{
                mensaje="Error, "+e.getMessage();
            }
            model.addAttribute("equipo", equipo);
        }
        model.addAttribute("listaEntrenadores", entrenadorService.listarEntrenadores());
        model.addAttribute("listaTorneos", torneoService.listarTorneos());
        model.addAttribute("mensaje",mensaje);
        model.addAttribute("tipoMensaje",tipoMensaje);
        return "equipos";
    }
}
