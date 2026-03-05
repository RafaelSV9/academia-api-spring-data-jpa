package com.rafaelsv9.academia.controller;

import com.rafaelsv9.academia.dto.matricula.CreateMatriculaRequest;
import com.rafaelsv9.academia.dto.matricula.MatriculaResponse;
import com.rafaelsv9.academia.service.MatriculaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/matriculas")
@RequiredArgsConstructor
public class MatriculaController {

  private final MatriculaService matriculaService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public MatriculaResponse criar(@Valid @RequestBody CreateMatriculaRequest req) {
    return matriculaService.criar(req);
  }

  @GetMapping
  public List<MatriculaResponse> listar() {
    return matriculaService.listar();
  }

  @GetMapping("/aluno/{alunoId}")
  public MatriculaResponse buscarPorAluno(@PathVariable Long alunoId) {
    return matriculaService.buscarPorAluno(alunoId);
  }
}
