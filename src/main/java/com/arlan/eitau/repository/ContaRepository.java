package com.arlan.eitau.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arlan.eitau.entities.Conta;
import com.arlan.eitau.entities.Usuario;

public interface ContaRepository extends JpaRepository<Conta, Long> {

	boolean existsByUsuario(Usuario usuario);

	Conta findByUsuario(Usuario usuario);

}
