package com.AspNet.Eventos.service.Interface;

import com.AspNet.Eventos.model.Entrenador;
import java.util.List;

public interface IEntrenadorService {
    boolean registrarEntrenador(Entrenador entrenador);
    Entrenador obtenerEntrenador(Integer id);
    Entrenador buscarPorDocumento(String documento);
    List<Entrenador> listarEntrenadores();
    boolean modificarEntrenador(Entrenador entrenador);
    boolean removerEntrenador(Integer id);
}
