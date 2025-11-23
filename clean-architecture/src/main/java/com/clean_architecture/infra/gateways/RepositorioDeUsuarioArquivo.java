package com.clean_architecture.infra.gateways;


import com.clean_architecture.application.gateways.RepositorioDeUsuario;
import com.clean_architecture.domain.entities.usuario.Usuario;

import java.util.ArrayList;
import java.util.List;

public class RepositorioDeUsuarioArquivo implements RepositorioDeUsuario {

    List<Usuario> listaUsuarios = new ArrayList<>();


    @Override
    public Usuario cadastrarUsuario(Usuario usuario) {
        this.listaUsuarios.add(usuario);
        return usuario;
    }

    @Override
    public List<Usuario> listarTodos() {
        return this.listaUsuarios;
    }
}
