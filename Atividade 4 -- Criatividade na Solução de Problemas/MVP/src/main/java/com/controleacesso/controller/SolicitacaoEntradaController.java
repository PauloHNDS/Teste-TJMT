package com.controleacesso.controller;

import com.controleacesso.model.solicitacaoEntrada.SolicitacaoEntrada;
import com.controleacesso.repository.SolicitacaoEntradaRepository;
import com.controleacesso.service.SolicitacaoEntradaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/solicitacao-entrada")
public class SolicitacaoEntradaController {

    private final SolicitacaoEntradaRepository solicitacaoEntradaRepository;
    private final SolicitacaoEntradaService solicitacaoEntradaService;

    public SolicitacaoEntradaController(SolicitacaoEntradaRepository solicitacaoEntradaRepository, SolicitacaoEntradaService solicitacaoEntradaService) {
        this.solicitacaoEntradaRepository = solicitacaoEntradaRepository;
        this.solicitacaoEntradaService = solicitacaoEntradaService;
    }

    @GetMapping
    public List<SolicitacaoEntrada> get() {
        return solicitacaoEntradaRepository.findAll();
    }

    @GetMapping("{id}")
    public Optional<SolicitacaoEntrada> getById(long id) {
        return solicitacaoEntradaRepository.findById(id);
    }

    @PostMapping
    public SolicitacaoEntrada cadastrar(SolicitacaoEntrada solicitacaoEntrada) {
        return solicitacaoEntradaService.cadastrar(solicitacaoEntrada);
    }

    @PutMapping("{id}")
    public SolicitacaoEntrada atualizar(SolicitacaoEntrada solicitacaoEntrada, long id) {
        return solicitacaoEntradaService.atualizar(solicitacaoEntrada, id);
    }

    @DeleteMapping("{id}")
    public void apagar(long id) {
        this.solicitacaoEntradaService.apagar(id);
    }

}
