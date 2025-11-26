package com.arlan.eitau.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arlan.eitau.entities.Transacao;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

}
