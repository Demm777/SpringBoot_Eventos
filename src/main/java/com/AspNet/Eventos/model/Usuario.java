package com.AspNet.Eventos.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "usuarios")
public class Usuario implements Serializable{
    //atributo de control
    private static final long serialVersionUID =1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_usuario")
    private Integer idUsuario;
    
    @Column(nullable=false, unique=true, length=20)
    private String login;
    
    @Column(nullable=false, length=50)
    private String pass;

    public Usuario() {
    }

    public Usuario(Integer idUsuario, String login, String pass) {
        this.idUsuario = idUsuario;
        this.login = login;
        this.pass = pass;
    }

    public Usuario(String login, String pass) {
        this.login = login;
        this.pass = pass;
    }
    
    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }
    
}
