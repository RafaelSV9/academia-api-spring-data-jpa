package com.rafaelsv9.academia.repository;

import com.rafaelsv9.academia.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
  Optional<Aluno> findByCpf(String cpf);
  List<Aluno> findByBairro(String bairro);
  List<Aluno> findByNomeContainingIgnoreCase(String nome);
}
