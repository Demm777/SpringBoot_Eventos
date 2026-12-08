package com.AspNet.Eventos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.AspNet.Eventos.model.Municipio;

public interface MunicipioRepository extends JpaRepository<Municipio, Integer> {
    Municipio findByNombre(String nombre);
}
