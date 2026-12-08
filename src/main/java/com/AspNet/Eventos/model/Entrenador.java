package com.AspNet.Eventos.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name = "entrenadores")
public class Entrenador implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_entrenador")
    private Integer idEntrenador;

    @Column(nullable = false, length = 10, unique = true)
    private String documento;

    @Column (nullable = false, length = 30)
    private String nombres;

    @Column (nullable = false)
    private String apellidos;

    @Column (nullable = false, unique = true)
    private String correo;

    @Column(nullable = false, length = 10, unique = true)
    private String celular;

    @Column (nullable = false, length = 3)
    private String rh;

    @Column (nullable = false, length = 15)
    private String eps;

    @OneToOne(mappedBy = "entrenador")
    private Equipo equipo;

    public Entrenador() {
    }

    public Entrenador(String documento, String nombres, String apellidos, String correo, String celular, String rh,
            String eps, Equipo equipo) {
        this.documento = documento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.celular = celular;
        this.rh = rh;
        this.eps = eps;
        this.equipo = equipo;
    }

    public Entrenador(Integer idEntrenador, String documento, String nombres, String apellidos, String correo,
            String celular, String rh, String eps, Equipo equipo) {
        this.idEntrenador = idEntrenador;
        this.documento = documento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.celular = celular;
        this.rh = rh;
        this.eps = eps;
        this.equipo = equipo;
    }

    public Integer getIdEntrenador() {
        return idEntrenador;
    }

    public void setIdEntrenador(Integer idEntrenador) {
        this.idEntrenador = idEntrenador;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getRh() {
        return rh;
    }

    public void setRh(String rh) {
        this.rh = rh;
    }

    public String getEps() {
        return eps;
    }

    public void setEps(String eps) {
        this.eps = eps;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    
}
