package com.controleacesso.service;

import com.controleacesso.model.visitante.Visitante;
import com.controleacesso.repository.VisitanteRepository;
import org.springframework.stereotype.Service;

@Service
public class VisitanteService {

    private final VisitanteRepository visitanteRepository;

    public VisitanteService(VisitanteRepository visitanteRepository) {
        this.visitanteRepository = visitanteRepository;
    }

    public Visitante salvar(Visitante visitante) {
        return visitanteRepository.save(visitante);
    }

    public Visitante atualizar(Visitante visitante, long id) {
        return visitanteRepository.save(visitante);
    }

    public void apagar(long id) {
        var visitante = visitanteRepository.findById(id);
        visitante.ifPresent(this.visitanteRepository::delete);
    }

}
