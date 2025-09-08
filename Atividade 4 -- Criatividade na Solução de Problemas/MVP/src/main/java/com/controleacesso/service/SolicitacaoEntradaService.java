package com.controleacesso.service;

import com.controleacesso.model.solicitacaoEntrada.SolicitacaoEntrada;
import com.controleacesso.repository.SolicitacaoEntradaRepository;
import org.springframework.stereotype.Service;

@Service
public class SolicitacaoEntradaService {

    private final SolicitacaoEntradaRepository solicitacaoEntradaRepository;

    public SolicitacaoEntradaService(SolicitacaoEntradaRepository solicitacaoEntradaRepository) {
        this.solicitacaoEntradaRepository = solicitacaoEntradaRepository;
    }

    public SolicitacaoEntrada cadastrar(SolicitacaoEntrada solicitacaoEntrada) {
        return  this.solicitacaoEntradaRepository.save(solicitacaoEntrada);
    }

    public SolicitacaoEntrada atualizar(SolicitacaoEntrada solicitacaoEntrada, long id ) {
        return  this.solicitacaoEntradaRepository.save(solicitacaoEntrada);
    }

    public void apagar(long id) {
        var solicitacao = this.solicitacaoEntradaRepository.findById(id);
        solicitacao.ifPresent(this.solicitacaoEntradaRepository::delete);
    }

}
