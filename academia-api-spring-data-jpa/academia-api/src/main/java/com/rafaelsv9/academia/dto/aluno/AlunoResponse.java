package com.rafaelsv9.academia.dto.aluno;

import java.time.LocalDate;

public record AlunoResponse(
    Long id,
    String nome,
    String cpf,
    String bairro,
    LocalDate dataDeNascimento,
    Long matriculaId,
    Integer totalAvaliacoes
) {}
