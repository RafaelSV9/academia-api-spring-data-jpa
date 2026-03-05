package com.rafaelsv9.academia.dto.aluno;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record CreateAlunoRequest(
    @NotBlank @Size(min = 3, max = 120) String nome,
    @NotBlank @Pattern(regexp = "\\d{11}", message = "cpf deve ter 11 dígitos numéricos") String cpf,
    @NotBlank @Size(min = 2, max = 80) String bairro,
    @NotNull LocalDate dataDeNascimento
) {}
