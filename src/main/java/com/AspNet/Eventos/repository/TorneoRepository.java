package com.AspNet.Eventos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.AspNet.Eventos.model.Torneo;

public interface TorneoRepository extends JpaRepository<Torneo, Integer> {
    Torneo findByNombre(String nombre);
    List<Torneo> findByMunicipioIdMunicipio(Integer idMunicipio);
    List<Torneo> findByEquiposIdEquipo(Integer idEquipo);
}
