package com.AspNet.Eventos.service.Implement;

import java.util.List;

import org.springframework.stereotype.Service;

import com.AspNet.Eventos.model.Torneo;
import com.AspNet.Eventos.repository.TorneoRepository;
import com.AspNet.Eventos.service.Interface.ITorneoService;

@Service 
public class TorneoServiceImpl implements ITorneoService {
    private final TorneoRepository torneoRepository;

    public TorneoServiceImpl(TorneoRepository torneoRepository) {
        this.torneoRepository = torneoRepository;
    }

    @Override
    public boolean registrarTorneo(Torneo torneo) {
        torneoRepository.save(torneo);
        return true;
    }

    @Override
    public Torneo obtenerTorneo(Integer id) {
        return torneoRepository.findById(id).orElse(null);
    }

    @Override
    public Torneo buscarPorNombre(String nombre) {
        return torneoRepository.findByNombre(nombre);
    }

    @Override
    public List<Torneo> listarTorneos() {
        return torneoRepository.findAll();
    }

    @Override
    public boolean modificarTorneo(Torneo torneo) {
        torneoRepository.save(torneo);
        return true;
    }

    @Override
    public boolean removerTorneo(Integer id) {
        torneoRepository.deleteById(id);
        return true;
    }

    @Override
    public List<Torneo> listarMunicipiosPorTorneo(Integer idMunicipio) {
        return torneoRepository.findByMunicipioIdMunicipio(idMunicipio);
    }

    @Override
    public List<Torneo> listarEquiposPorTorneo(Integer idEquipo) {
        return torneoRepository.findByEquiposIdEquipo(idEquipo);
    }

    
}
