package com.sem_clean_architecture.repository;

import com.sem_clean_architecture.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
