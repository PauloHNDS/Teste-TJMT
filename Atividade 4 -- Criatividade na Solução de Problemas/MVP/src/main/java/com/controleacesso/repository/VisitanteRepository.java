package com.controleacesso.repository;

import com.controleacesso.model.visitante.Visitante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VisitanteRepository extends JpaRepository<Visitante,Long> {
}
