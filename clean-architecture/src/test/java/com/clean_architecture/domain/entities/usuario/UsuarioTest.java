package com.clean_architecture.domain.entities.usuario;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class UsuarioTest {
    @Test
    public void naoDeveCadastrarUsuarioComCpfNoFormatoInvalido(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Usuario("082.678.820-3", "Alex", LocalDate.parse("1990-03-02"), "alex@email.com");
        });

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Usuario("08267882030", "Alex", LocalDate.parse("1990-03-02"), "alex@email.com");
        });

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Usuario("", "Alex", LocalDate.parse("1990-03-02"), "alex@email.com");
        });
    }

    @Test
    public void deveCriarUsuarioUsandoFabricaDeUsuario(){
        FabricaUsuario fabricaUsuario = new FabricaUsuario();
        Usuario usuario = fabricaUsuario.comNomeCpfNascimento("Ana", "082.678.820-30",  LocalDate.parse("1990-03-02"));
        Assertions.assertEquals("Ana", usuario.getNome());

        usuario = fabricaUsuario.incluiEndereco("75143-490", 40, "A");

        Assertions.assertEquals("75143-490", usuario.getEndereco().getCep());
    }
}
