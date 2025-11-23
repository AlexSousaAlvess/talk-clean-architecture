package com.clean_architecture.application.usecases;

import com.clean_architecture.application.gateways.RepositorioDeUsuario;
import com.clean_architecture.domain.entities.usuario.Usuario;

import java.util.List;

public class ListarUsuarios {
    private final com.clean_architecture.application.gateways.RepositorioDeUsuario respositorioDeUsuario;

    public ListarUsuarios(com.clean_architecture.application.gateways.RepositorioDeUsuario respositorioDeUsuario) {
        this.respositorioDeUsuario = respositorioDeUsuario;
    }

    public List<com.clean_architecture.domain.entities.usuario.Usuario> obterListaUsuarios(){
        return this.respositorioDeUsuario.listarTodos();
    }
}
