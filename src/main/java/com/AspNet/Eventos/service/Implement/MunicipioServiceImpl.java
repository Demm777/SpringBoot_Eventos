package com.AspNet.Eventos.service.Implement;

import java.util.List;

import org.springframework.stereotype.Service;

import com.AspNet.Eventos.model.Municipio;
import com.AspNet.Eventos.repository.MunicipioRepository;
import com.AspNet.Eventos.service.Interface.IMunicipioService;

@Service 
public class MunicipioServiceImpl implements IMunicipioService {
    private final MunicipioRepository municipioRepository;

    public MunicipioServiceImpl(MunicipioRepository municipioRepository) {
        this.municipioRepository = municipioRepository;
    }

    @Override
    public boolean registrarMunicipio(Municipio municipio) {
        municipioRepository.save(municipio);
        return true;
    }

    @Override
    public Municipio obtenerMunicipio(Integer id) {
        return municipioRepository.findById(id).orElse(null);
    }

    @Override
    public Municipio buscarPorNombre(String nombre) {
        return municipioRepository.findByNombre(nombre);
    }

    @Override
    public List<Municipio> listarMunicipios() {
        return municipioRepository.findAll();
    }

    @Override
    public boolean modificarMunicipio(Municipio municipio) {
        municipioRepository.save(municipio);
        return true;
    }

    @Override
    public boolean removerMunicipio(Integer id) {
        municipioRepository.deleteById(id);
        return true ;
    }

}
