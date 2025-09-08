package com.controleacesso.controller;

import com.controleacesso.model.visitante.Visitante;
import com.controleacesso.repository.VisitanteRepository;
import com.controleacesso.service.VisitanteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/visitante")
public class VisitanteController {

    private final VisitanteRepository visitanteRepository;
    private final VisitanteService visitanteService;

    public VisitanteController(VisitanteRepository visitanteRepository, VisitanteService visitanteService) {
        this.visitanteRepository = visitanteRepository;
        this.visitanteService = visitanteService;
    }

    @GetMapping
    public List<Visitante> get() {
        return visitanteRepository.findAll();
    }

    @GetMapping("{id}")
    public Optional<Visitante> getById(long id) {
        return visitanteRepository.findById(id);
    }

    @PostMapping
    public Visitante cadastrar(Visitante visitante) {
        return visitanteService.salvar(visitante);
    }

    @PutMapping("{id}")
    public Visitante atualizar(Visitante visitante, long id) {
        return visitanteService.atualizar(visitante, id);
    }

    @DeleteMapping("{id}")
    public void apagar(long id) {
        visitanteService.apagar(id);
    }

}
