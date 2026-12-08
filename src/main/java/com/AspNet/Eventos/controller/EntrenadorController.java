package com.AspNet.Eventos.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.AspNet.Eventos.model.Entrenador;
import com.AspNet.Eventos.service.Interface.IEntrenadorService;
import com.AspNet.Eventos.service.Interface.IEquipoService;

@Controller 
@RequestMapping ("/entrenadores")
public class EntrenadorController {
    private final IEntrenadorService entrenadorService;
    private final IEquipoService equipoService;

    public EntrenadorController(IEntrenadorService entrenadorService, IEquipoService equipoService) {
        this.entrenadorService = entrenadorService;
        this.equipoService = equipoService;
    }

    @GetMapping
    public String verFormulario(Model model) {
        model.addAttribute("entrenador", new Entrenador());
        model.addAttribute("listaEquipos", equipoService.listarEquipos());
        return "entrenadores";
    }

    @PostMapping 
    public String procesarAccion(@RequestParam (required = false) String accion,
                                 @RequestParam (required = false) String documento,
                                 @ModelAttribute Entrenador entrenador,
                                 Model model) {
        String mensaje="";
        String tipoMensaje="exito";
        try {
            if ("crear".equals(accion)) {
                entrenadorService.registrarEntrenador(entrenador);
                mensaje="El Entrenador '"+entrenador.getNombres()+" "+entrenador.getApellidos()+"' ha sido registrado";
                model.addAttribute("entrenador", new Entrenador());
            }else if("modificar".equals(accion)){
                entrenadorService.modificarEntrenador(entrenador);
                mensaje="El Entrenador '"+entrenador.getNombres()+" "+entrenador.getApellidos()+"' ha sido modificado";
                model.addAttribute("entrenador", new Entrenador());
            }else if("eliminar".equals(accion)){
                entrenadorService.removerEntrenador(entrenador.getIdEntrenador());
                mensaje="El Entrenador '"+entrenador.getNombres()+" "+entrenador.getApellidos()+"' ha sido eliminado";
                model.addAttribute("entrenador", new Entrenador());
            }else if("buscar".equals(accion)){
                Entrenador encontrado = entrenadorService.buscarPorDocumento(documento);
                if(encontrado != null){
                    model.addAttribute("entrenador", encontrado);
                    mensaje="Entrenador encontrado";
                }else{
                    mensaje="No se encontró un entrenador con el documento: "+documento;
                    tipoMensaje="error";
                    model.addAttribute("entrenador", entrenador);
                }
            }else if("listar".equals(accion)){
                List<Entrenador> lista=entrenadorService.listarEntrenadores();
                model.addAttribute("listaEntrenadores", lista);
                return "list/listaEntrenadores";
            }
        } catch (Exception e) {
            tipoMensaje="error";
            String errStr = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if(errStr.contains("duplicate")){
                if(errStr.contains("nombre")){
                    mensaje="Error, ya existe un entrenador con el nombre '"+entrenador.getNombres()+" "+entrenador.getApellidos()+"' ingresado";
                }
            }else{
                mensaje="Error, "+e.getMessage();
            }
            model.addAttribute("entrenador", entrenador);
        }
        model.addAttribute("mensaje",mensaje);
        model.addAttribute("tipoMensaje",tipoMensaje);
        return "entrenadores";
    }
}
