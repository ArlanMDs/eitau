package com.arlan.eitau.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.arlan.eitau.entities.Cliente;
import com.arlan.eitau.entities.Usuario;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

	Cliente findByUsuario(Usuario usuario);

	Cliente findByDocumento(String documento);

	Cliente findByEmail(String email);

	@Query("SELECT c FROM Cliente c WHERE c.documento = :documento AND c.id <> :id")
	Cliente existByDocumentoAndNotId(@Param("documento") String documento, @Param("id") Long id);

	@Query("SELECT c FROM Cliente c WHERE c.email = :email AND c.id <> :id")
	Cliente existByEmailAndNotId(@Param("email") String email, @Param("id") Long id);

}
