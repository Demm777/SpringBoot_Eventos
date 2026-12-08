package com.AspNet.Eventos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.AspNet.Eventos.model.Entrenador;

public interface EntrenadorRepository extends JpaRepository<Entrenador, Integer> {
    Entrenador findByDocumento(String documento);
}
