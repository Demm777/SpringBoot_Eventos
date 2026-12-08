package com.AspNet.Eventos.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name = "equipos")
public class Equipo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id_equipo")
    private Integer idEquipo;

    @Column(nullable = false, length = 20, unique = true)
    private String nombre;

    @Column(nullable = false, length = 20)
    private String disciplina;

    @Column(nullable = false, length = 20)
    private String localidad;

    @OneToOne
    @JoinColumn(name = "id_entrenador", nullable = false, unique = true)
    private Entrenador entrenador;

    @ManyToMany
    @JoinTable(
        name = "TorneoEquipo",
        joinColumns = @JoinColumn(name = "id_equipo"),
        inverseJoinColumns = @JoinColumn(name = "id_torneo")
    )
    private List<Torneo> torneos = new ArrayList<>();

    public Equipo() {
    }

    public Equipo(String nombre, String disciplina, String localidad, Entrenador entrenador, List<Torneo> torneos) {
        this.nombre = nombre;
        this.disciplina = disciplina;
        this.localidad = localidad;
        this.entrenador = entrenador;
        this.torneos = torneos;
    }

    public Equipo(Integer idEquipo, String nombre, String disciplina, String localidad, Entrenador entrenador,
            List<Torneo> torneos) {
        this.idEquipo = idEquipo;
        this.nombre = nombre;
        this.disciplina = disciplina;
        this.localidad = localidad;
        this.entrenador = entrenador;
        this.torneos = torneos;
    }

    public Integer getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(Integer idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }

    public List<Torneo> getTorneos() {
        return torneos;
    }

    public void setTorneos(List<Torneo> torneos) {
        this.torneos = torneos;
    }

    
}
