package com.AspNet.Eventos.service.Implement;

import java.util.List;

import org.springframework.stereotype.Service;

import com.AspNet.Eventos.model.Equipo;
import com.AspNet.Eventos.repository.EquipoRepository;
import com.AspNet.Eventos.service.Interface.IEquipoService;

@Service 
public class EquipoServiceImpl implements IEquipoService {
    private final EquipoRepository equipoRepository;

    public EquipoServiceImpl(EquipoRepository equipoRepository) {
        this.equipoRepository = equipoRepository;
    }

    @Override
    public boolean registrarEquipo(Equipo equipo) {
        equipoRepository.save(equipo);
        return true;
    }

    @Override
    public Equipo obtenerEquipo(Integer id) {
        return equipoRepository.findById(id).orElse(null);
    }

    @Override
    public Equipo buscarPorNombre(String nombre) {
        return equipoRepository.findByNombre(nombre);
    }

    @Override
    public List<Equipo> listarEquipos() {
        return equipoRepository.findAll();
    }

    @Override
    public boolean modificarEquipo(Equipo equipo) {
        equipoRepository.save(equipo);
        return true;
    }

    @Override
    public boolean removerEquipo(Integer id) {
        if (id == null) {
        return false;
    }
    Equipo equipo = equipoRepository.findById(id).orElse(null);
    if (equipo == null) {
        return false;
    }

    if (equipo.getEntrenador() != null) {
        equipo.getEntrenador().setEquipo(null);
    }

    if (equipo.getTorneos() != null && !equipo.getTorneos().isEmpty()) {
        equipo.getTorneos().clear();
    }

    equipoRepository.delete(equipo);
    equipoRepository.flush();
    return true;
    }

    @Override
    public List<Equipo> listarEntrenadoresPorEquipo(Integer idEntrenador) {
        return equipoRepository.findByEntrenadorIdEntrenador(idEntrenador);
    }

    @Override
    public List<Equipo> listarTorneosPorEquipo(Integer idTorneo) {
        return equipoRepository.findByTorneosIdTorneo(idTorneo);
    }

}
