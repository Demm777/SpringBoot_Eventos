package com.AspNet.Eventos.service.Interface;

import java.util.List;

import com.AspNet.Eventos.model.Torneo;

public interface ITorneoService {
    boolean registrarTorneo(Torneo torneo);
    Torneo obtenerTorneo(Integer id);
    Torneo buscarPorNombre(String nombre);
    List<Torneo> listarTorneos();
    boolean modificarTorneo(Torneo torneo);
    boolean removerTorneo(Integer id);
    List<Torneo> listarMunicipiosPorTorneo(Integer idMunicipio);
    List<Torneo> listarEquiposPorTorneo(Integer idEquipo);
}
