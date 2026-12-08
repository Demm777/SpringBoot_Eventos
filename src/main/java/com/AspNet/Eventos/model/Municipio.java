package com.AspNet.Eventos.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity 
@Table (name = "municipios")
public class Municipio implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_municipio")
    private Integer idMunicipio;

    @Column (nullable = false, length = 25, unique = true)
    private String nombre;

    @OneToMany (mappedBy = "municipio")
    private List<Torneo> torneos = new ArrayList<>();

    public Municipio() {
    }

    public Municipio(String nombre, List<Torneo> torneos) {
        this.nombre = nombre;
        this.torneos = torneos;
    }

    public Municipio(Integer idMunicipio, String nombre, List<Torneo> torneos) {
        this.idMunicipio = idMunicipio;
        this.nombre = nombre;
        this.torneos = torneos;
    }

    public Integer getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(Integer idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Torneo> getTorneos() {
        return torneos;
    }

    public void setTorneos(List<Torneo> torneos) {
        this.torneos = torneos;
    }

    
}
