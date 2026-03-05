package com.rafaelsv9.academia.dto.matricula;

import jakarta.validation.constraints.NotNull;

public record CreateMatriculaRequest(
    @NotNull Long alunoId
) {}
