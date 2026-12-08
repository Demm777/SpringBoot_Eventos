package com.AspNet.Eventos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.AspNet.Eventos.model.Equipo;

public interface EquipoRepository extends JpaRepository<Equipo, Integer> {
    Equipo findByNombre(String nombre);
    List<Equipo> findByEntrenadorIdEntrenador(Integer idEntrenador);
    List<Equipo> findByTorneosIdTorneo(Integer idTorneo);
}
