package com.rafaelsv9.academia.dto.matricula;

import java.time.LocalDateTime;

public record MatriculaResponse(
    Long id,
    Long alunoId,
    LocalDateTime dataDaMatricula
) {}
