package com.AspNet.Eventos.service.Implement;

import java.util.List;

import org.springframework.stereotype.Service;

import com.AspNet.Eventos.model.Entrenador;
import com.AspNet.Eventos.repository.EntrenadorRepository;
import com.AspNet.Eventos.service.Interface.IEntrenadorService;

@Service 
public class EntrenadorServiceImpl implements IEntrenadorService {
    private final EntrenadorRepository entrenadorRepository;


    public EntrenadorServiceImpl(EntrenadorRepository entrenadorRepository) {
        this.entrenadorRepository = entrenadorRepository;
    }

    @Override
    public boolean registrarEntrenador(Entrenador entrenador) {
        entrenadorRepository.save(entrenador);
        return true;
    }

    @Override
    public Entrenador obtenerEntrenador(Integer id) {
        return entrenadorRepository.findById(id).orElse(null);
    }

    @Override
    public Entrenador buscarPorDocumento(String documento) {
        return entrenadorRepository.findByDocumento(documento);
    }

    @Override
    public List<Entrenador> listarEntrenadores() {
        return entrenadorRepository.findAll();
    }

    @Override
    public boolean modificarEntrenador(Entrenador entrenador) {
        entrenadorRepository.save(entrenador);
        return true;
    }

    @Override
    public boolean removerEntrenador(Integer id) {
        entrenadorRepository.deleteById(id);
        return true;
    }

}
