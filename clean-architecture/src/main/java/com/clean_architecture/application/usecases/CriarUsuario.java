package com.clean_architecture.application.usecases;


import com.clean_architecture.application.gateways.RepositorioDeUsuario;
import com.clean_architecture.domain.entities.usuario.Usuario;

public class CriarUsuario {

    private final RepositorioDeUsuario repositorioDeUsuario;

    public CriarUsuario(RepositorioDeUsuario repositorioDeUsuario) {
        this.repositorioDeUsuario = repositorioDeUsuario;
    }

    public Usuario cadastrarUsuario(Usuario usuario) {
        return repositorioDeUsuario.cadastrarUsuario(usuario);
    }
}
