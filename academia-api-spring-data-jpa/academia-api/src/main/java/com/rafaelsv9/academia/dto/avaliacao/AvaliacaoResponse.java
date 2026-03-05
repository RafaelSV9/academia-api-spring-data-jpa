package com.rafaelsv9.academia.dto.avaliacao;

import java.time.LocalDateTime;

public record AvaliacaoResponse(
    Long id,
    Long alunoId,
    LocalDateTime dataDaAvaliacao,
    Double peso,
    Double altura,
    Double imc
) {}
