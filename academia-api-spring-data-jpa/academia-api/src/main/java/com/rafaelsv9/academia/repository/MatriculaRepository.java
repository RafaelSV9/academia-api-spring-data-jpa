package com.rafaelsv9.academia.repository;

import com.rafaelsv9.academia.entity.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
  Optional<Matricula> findByAlunoId(Long alunoId);
  boolean existsByAlunoId(Long alunoId);
}
