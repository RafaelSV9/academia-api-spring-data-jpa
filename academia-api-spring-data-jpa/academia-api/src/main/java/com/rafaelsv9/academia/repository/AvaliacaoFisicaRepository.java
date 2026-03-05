package com.rafaelsv9.academia.repository;

import com.rafaelsv9.academia.entity.AvaliacaoFisica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AvaliacaoFisicaRepository extends JpaRepository<AvaliacaoFisica, Long> {
  List<AvaliacaoFisica> findByAlunoIdOrderByDataDaAvaliacaoDesc(Long alunoId);
  Optional<AvaliacaoFisica> findTopByAlunoIdOrderByDataDaAvaliacaoDesc(Long alunoId);
}
