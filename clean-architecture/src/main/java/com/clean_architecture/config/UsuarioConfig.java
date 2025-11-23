package com.clean_architecture.config;


import com.clean_architecture.application.gateways.RepositorioDeUsuario;
import com.clean_architecture.application.usecases.CriarUsuario;
import com.clean_architecture.application.usecases.ListarUsuarios;
import com.clean_architecture.infra.gateways.RepositorioDeUsuarioJpa;
import com.clean_architecture.infra.gateways.UsuarioEntityMapper;
import com.clean_architecture.infra.persistence.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UsuarioConfig {

    @Bean
    CriarUsuario criarUsuario(com.clean_architecture.application.gateways.RepositorioDeUsuario repositorioDeUsuario) {
        return new CriarUsuario(repositorioDeUsuario);
    }

    @Bean
    RepositorioDeUsuarioJpa criaRepositorioDeUsuarioJpa(UsuarioRepository usuarioRepository, UsuarioEntityMapper usuarioEntityMapper) {
        return new RepositorioDeUsuarioJpa(usuarioRepository, usuarioEntityMapper);
    }

    @Bean
    ListarUsuarios listarUsuarios(RepositorioDeUsuario repositorioDeUsuario) {
        return new ListarUsuarios(repositorioDeUsuario);
    }

    @Bean
    UsuarioEntityMapper retornaMapper() {
        return new UsuarioEntityMapper();
    }

}
