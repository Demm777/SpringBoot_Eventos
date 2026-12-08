package com.AspNet.Eventos.service.Interface;

import java.util.List;

import com.AspNet.Eventos.model.Municipio;

public interface IMunicipioService {
    boolean registrarMunicipio(Municipio municipio);
    Municipio obtenerMunicipio(Integer id);
    Municipio buscarPorNombre(String nombre);
    List<Municipio> listarMunicipios();
    boolean modificarMunicipio(Municipio municipio);
    boolean removerMunicipio(Integer id);
}
