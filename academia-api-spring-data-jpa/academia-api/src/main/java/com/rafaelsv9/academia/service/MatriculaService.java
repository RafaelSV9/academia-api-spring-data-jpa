package com.rafaelsv9.academia.service;

import com.rafaelsv9.academia.dto.matricula.CreateMatriculaRequest;
import com.rafaelsv9.academia.dto.matricula.MatriculaResponse;
import com.rafaelsv9.academia.entity.Matricula;
import com.rafaelsv9.academia.exception.BadRequestException;
import com.rafaelsv9.academia.exception.ResourceNotFoundException;
import com.rafaelsv9.academia.repository.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MatriculaService {

  private final MatriculaRepository matriculaRepository;
  private final AlunoService alunoService;

  @Transactional
  public MatriculaResponse criar(CreateMatriculaRequest req) {
    var aluno = alunoService.getAlunoEntity(req.alunoId());

    if (matriculaRepository.existsByAlunoId(aluno.getId())) {
      throw new BadRequestException("Aluno já possui matrícula.");
    }

    Matricula m = Matricula.builder()
        .aluno(aluno)
        .dataDaMatricula(LocalDateTime.now())
        .build();

    m = matriculaRepository.save(m);
    return toResponse(m);
  }

  @Transactional(readOnly = true)
  public List<MatriculaResponse> listar() {
    return matriculaRepository.findAll().stream().map(this::toResponse).toList();
  }

  @Transactional(readOnly = true)
  public MatriculaResponse buscarPorAluno(Long alunoId) {
    var m = matriculaRepository.findByAlunoId(alunoId)
        .orElseThrow(() -> new ResourceNotFoundException("Matrícula não encontrada para alunoId=" + alunoId));
    return toResponse(m);
  }

  private MatriculaResponse toResponse(Matricula m) {
    return new MatriculaResponse(m.getId(), m.getAluno().getId(), m.getDataDaMatricula());
  }
}
