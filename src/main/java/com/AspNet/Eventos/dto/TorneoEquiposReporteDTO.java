package com.AspNet.Eventos.dto;

import java.util.ArrayList;
import java.util.List;

public class TorneoEquiposReporteDTO {
    private Integer idTorneo;
    private String nombreTorneo;
    private String categoriaTorneo;
    private String municipioTorneo;
    private List<EquipoDetalleDTO> equiposInscritos = new ArrayList<>();

    public TorneoEquiposReporteDTO() {
    }

    public Integer getIdTorneo() { return idTorneo; }
    public void setIdTorneo(Integer idTorneo) { this.idTorneo = idTorneo; }

    public String getNombreTorneo() { return nombreTorneo; }
    public void setNombreTorneo(String nombreTorneo) { this.nombreTorneo = nombreTorneo; }

    public String getCategoriaTorneo() { return categoriaTorneo; }
    public void setCategoriaTorneo(String categoriaTorneo) { this.categoriaTorneo = categoriaTorneo; }

    public String getMunicipioTorneo() { return municipioTorneo; }
    public void setMunicipioTorneo(String municipioTorneo) { this.municipioTorneo = municipioTorneo; }

    public List<EquipoDetalleDTO> getEquiposInscritos() { return equiposInscritos; }
    public void setEquiposInscritos(List<EquipoDetalleDTO> equiposInscritos) { this.equiposInscritos = equiposInscritos; }
}