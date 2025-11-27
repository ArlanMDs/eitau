package com.arlan.eitau.repository;

import javax.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.arlan.eitau.entities.Cliente;
import com.arlan.eitau.entities.Conta;

public interface ContaRepository extends JpaRepository<Conta, Long> {

	Conta findByCliente(Cliente cliente);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT c FROM Conta c WHERE c.cliente.id = :idCliente")
	Conta buscarPorClienteIdParaTransferencia(@Param("idCliente") Long idCliente);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT c FROM Conta c WHERE c.id = :id")
	Conta buscarContaParaTransferencia(@Param("id") Long id);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT c FROM Conta c JOIN c.cliente cli WHERE cli.email = :email")
	Conta buscarPorEmailParaTransferencia(@Param("email") String email);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT c FROM Conta c JOIN c.cliente cli WHERE cli.documento = :doc")
	Conta buscarPorDocumentoParaTransferencia(@Param("doc") String documento);
}
