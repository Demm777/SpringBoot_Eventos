package com.AspNet.Eventos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.AspNet.Eventos.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Usuario findByLoginAndPass(String login, String pass);
    Usuario findByLogin(String login);
    
}
