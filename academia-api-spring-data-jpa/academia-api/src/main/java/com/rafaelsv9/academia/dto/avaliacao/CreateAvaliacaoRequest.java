package com.rafaelsv9.academia.dto.avaliacao;

import jakarta.validation.constraints.*;

public record CreateAvaliacaoRequest(
    @NotNull Long alunoId,
    @NotNull @Positive Double peso,
    @NotNull @Positive Double altura
) {}
