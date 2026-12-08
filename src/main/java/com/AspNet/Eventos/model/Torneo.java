package com.AspNet.Eventos.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name = "torneos")
public class Torneo implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_torneo")
    private Integer idTorneo;

    @Column (nullable = false, length = 20, unique = true)
    private String nombre;

    @Column (nullable = false, length = 20)
    private String categoria;

    @Column (nullable = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date fechaInicio;

    @Column (nullable = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date fechaFin;

    @ManyToOne 
    @JoinColumn (name = "id_municipio", nullable = false)
    private Municipio municipio;

    @ManyToMany(mappedBy = "torneos")
    private List<Equipo> equipos = new ArrayList<>();

    public Torneo() {
    }

    public Torneo(String nombre, String categoria, Date fechaInicio, Date fechaFin, Municipio municipio,
            List<Equipo> equipos) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.municipio = municipio;
        this.equipos = equipos;
    }

    public Torneo(Integer idTorneo, String nombre, String categoria, Date fechaInicio, Date fechaFin, Municipio municipio,
            List<Equipo> equipos) {
        this.idTorneo = idTorneo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.municipio = municipio;
        this.equipos = equipos;
    }

    public Integer getIdTorneo() {
        return idTorneo;
    }

    public void setIdTorneo(Integer idTorneo) {
        this.idTorneo = idTorneo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Municipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }

    public List<Equipo> getEquipos() {
        return equipos;
    }

    public void setEquipos(List<Equipo> equipos) {
        this.equipos = equipos;
    }
    
    
}
