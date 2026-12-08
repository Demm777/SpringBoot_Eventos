package com.AspNet.Eventos.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.AspNet.Eventos.model.Municipio;
import com.AspNet.Eventos.service.Interface.IMunicipioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller 
@RequestMapping ("/municipios")
public class MunicipioController {
    private final IMunicipioService municipioService;

    public MunicipioController(IMunicipioService municipioService) {
        this.municipioService = municipioService;
    }

    @GetMapping
    public String verFormulario(Model model) {
        model.addAttribute("municipio", new Municipio());
        return "municipios";
    }
    
    @PostMapping 
    public String procesarAccion(@RequestParam (required = false) String accion,
                                 @RequestParam (required = false) String nombre,
                                 @ModelAttribute Municipio municipio,
                                 Model model) {
        String mensaje="";
        String tipoMensaje="exito";
        try {
            if ("crear".equals(accion)) {
                municipioService.registrarMunicipio(municipio);
                mensaje="El Municipio '"+municipio.getNombre()+"' ha sido registrado";
                model.addAttribute("municipio", new Municipio());
            }else if("modificar".equals(accion)){
                municipioService.modificarMunicipio(municipio);
                mensaje="El Municipio '"+municipio.getNombre()+"' ha sido modificado";
                model.addAttribute("municipio", new Municipio());
            }else if("eliminar".equals(accion)){
                municipioService.removerMunicipio(municipio.getIdMunicipio());
                mensaje="El Municipio '"+municipio.getNombre()+"' ha sido eliminado";
                model.addAttribute("municipio", new Municipio());
            }else if("buscar".equals(accion)){
                Municipio encontrado = municipioService.buscarPorNombre(nombre);
                if(encontrado != null){
                    model.addAttribute("municipio", encontrado);
                    mensaje="Municipio encontrado";
                }else{
                    mensaje="No se encontró un municipio con el nombre: "+nombre;
                    tipoMensaje="error";
                    model.addAttribute("municipio", municipio);
                }
            }else if("listar".equals(accion)){
                List<Municipio> lista=municipioService.listarMunicipios();
                model.addAttribute("listaMunicipios", lista);
                return "list/listaMunicipios";
            }
        } catch (Exception e) {
            tipoMensaje="error";
            String errStr = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if(errStr.contains("duplicate")){
                if(errStr.contains("nombre")){
                    mensaje="Error, ya existe un municipio con el nombre '"+municipio.getNombre()+"' ingresado";
                }
            }else{
                mensaje="Error, "+e.getMessage();
            }
            model.addAttribute("municipio", municipio);
        }
        model.addAttribute("mensaje",mensaje);
        model.addAttribute("tipoMensaje",tipoMensaje);
        return "municipios";
    }

}
