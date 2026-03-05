package com.rafaelsv9.academia.dto.aluno;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record UpdateAlunoRequest(
    @NotBlank @Size(min = 3, max = 120) String nome,
    @NotBlank @Size(min = 2, max = 80) String bairro,
    @NotNull LocalDate dataDeNascimento
) {}
