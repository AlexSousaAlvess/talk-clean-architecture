package com.clean_architecture.infra.controller;

import com.clean_architecture.application.usecases.CriarUsuario;
import com.clean_architecture.application.usecases.ListarUsuarios;
import com.clean_architecture.domain.entities.usuario.Usuario;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final CriarUsuario criarUsuario;

    private final ListarUsuarios listarUsuarios;

    public UsuarioController(CriarUsuario criarUsuario, ListarUsuarios listarUsuarios) {
        this.criarUsuario = criarUsuario;
        this.listarUsuarios = listarUsuarios;
    }

    @PostMapping
    public UsuarioDto criarUsuario(@RequestBody UsuarioDto usuarioDto){
        Usuario usuarioSalvo = criarUsuario.cadastrarUsuario(new Usuario(usuarioDto.cpf(), usuarioDto.nome(), usuarioDto.nascimento(), usuarioDto.email()));
        return new UsuarioDto(usuarioSalvo.getCpf(), usuarioSalvo.getNome(), usuarioSalvo.getNascimento(), usuarioSalvo.getEmail());
    }

    @GetMapping
    public List<UsuarioDto> listarUsuarios(){
        return listarUsuarios
                .obterListaUsuarios()
                .stream()
                .map(u -> new UsuarioDto(u.getCpf(), u.getNome(), u.getNascimento(), u.getEmail())).collect(Collectors.toList());
    }

}
