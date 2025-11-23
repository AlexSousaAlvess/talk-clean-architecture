package com.clean_architecture.infra.gateways;

import com.clean_architecture.application.gateways.RepositorioDeUsuario;
import com.clean_architecture.domain.entities.usuario.Usuario;
import com.clean_architecture.infra.persistence.UsuarioEntity;
import com.clean_architecture.infra.persistence.UsuarioRepository;

import java.util.List;
import java.util.stream.Collectors;

public class RepositorioDeUsuarioJpa implements RepositorioDeUsuario {

    private final UsuarioRepository usuarioRepository;

    private final UsuarioEntityMapper mapper;

    public RepositorioDeUsuarioJpa(UsuarioRepository usuarioRepository, UsuarioEntityMapper mapper) {
        this.usuarioRepository = usuarioRepository;
        this.mapper = mapper;
    }

    @Override
    public Usuario cadastrarUsuario(Usuario usuario) {
        UsuarioEntity usuarioEntity = mapper.toEntity(usuario);
        usuarioRepository.save(usuarioEntity);
        return mapper.toDomain(usuarioEntity);
    }

    @Override
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll()
                .stream().map(u -> mapper.toDomain(u))
                .collect(Collectors.toList());
    }
}
