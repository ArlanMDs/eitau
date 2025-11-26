package com.arlan.eitau.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arlan.eitau.entities.Cliente;
import com.arlan.eitau.entities.Usuario;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

	Cliente findByUsuario(Usuario usuario);

}