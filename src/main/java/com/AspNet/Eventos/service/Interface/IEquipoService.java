package com.AspNet.Eventos.service.Interface;

import java.util.List;

import com.AspNet.Eventos.model.Equipo;

public interface IEquipoService {
    boolean registrarEquipo(Equipo equipo);
    Equipo obtenerEquipo(Integer id);
    Equipo buscarPorNombre(String nombre);
    List<Equipo> listarEquipos();
    boolean modificarEquipo(Equipo equipo);
    boolean removerEquipo(Integer id);
    List<Equipo> listarEntrenadoresPorEquipo(Integer idEntrenador);
    List<Equipo> listarTorneosPorEquipo(Integer idTorneo);
}
