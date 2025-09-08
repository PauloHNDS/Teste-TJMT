package com.controleacesso.repository;

import com.controleacesso.model.solicitacaoEntrada.SolicitacaoEntrada;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SolicitacaoEntradaRepository extends JpaRepository<SolicitacaoEntrada,Long> {
}
