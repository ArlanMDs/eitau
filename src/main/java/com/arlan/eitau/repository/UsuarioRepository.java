package com.arlan.eitau.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arlan.eitau.entities.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
}