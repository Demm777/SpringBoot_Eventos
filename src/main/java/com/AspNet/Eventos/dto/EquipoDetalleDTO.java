package com.AspNet.Eventos.dto;

public class EquipoDetalleDTO {
    private Integer idEquipo;
    private String nombreEquipo;
    private String disciplina;
    private String localidad;
    private String nombreEntrenador;
    private String celularEntrenador;

    public EquipoDetalleDTO() {
    }

    public EquipoDetalleDTO(Integer idEquipo, String nombreEquipo, String disciplina, String localidad,
                            String nombreEntrenador, String celularEntrenador) {
        this.idEquipo = idEquipo;
        this.nombreEquipo = nombreEquipo;
        this.disciplina = disciplina;
        this.localidad = localidad;
        this.nombreEntrenador = nombreEntrenador;
        this.celularEntrenador = celularEntrenador;
    }

    public Integer getIdEquipo() { return idEquipo; }
    public void setIdEquipo(Integer idEquipo) { this.idEquipo = idEquipo; }

    public String getNombreEquipo() { return nombreEquipo; }
    public void setNombreEquipo(String nombreEquipo) { this.nombreEquipo = nombreEquipo; }

    public String getDisciplina() { return disciplina; }
    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }

    public String getLocalidad() { return localidad; }
    public void setLocalidad(String localidad) { this.localidad = localidad; }

    public String getNombreEntrenador() { return nombreEntrenador; }
    public void setNombreEntrenador(String nombreEntrenador) { this.nombreEntrenador = nombreEntrenador; }

    public String getCelularEntrenador() { return celularEntrenador; }
    public void setCelularEntrenador(String celularEntrenador) { this.celularEntrenador = celularEntrenador; }
}