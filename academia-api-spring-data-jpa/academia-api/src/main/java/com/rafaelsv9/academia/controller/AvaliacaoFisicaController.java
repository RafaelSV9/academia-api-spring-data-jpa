package com.rafaelsv9.academia.controller;

import com.rafaelsv9.academia.dto.avaliacao.AvaliacaoResponse;
import com.rafaelsv9.academia.dto.avaliacao.CreateAvaliacaoRequest;
import com.rafaelsv9.academia.service.AvaliacaoFisicaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/avaliacoes")
@RequiredArgsConstructor
public class AvaliacaoFisicaController {

  private final AvaliacaoFisicaService avaliacaoService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public AvaliacaoResponse criar(@Valid @RequestBody CreateAvaliacaoRequest req) {
    return avaliacaoService.criar(req);
  }

  @GetMapping
  public List<AvaliacaoResponse> listar() {
    return avaliacaoService.listar();
  }

  @GetMapping("/aluno/{alunoId}")
  public List<AvaliacaoResponse> listarPorAluno(@PathVariable Long alunoId) {
    return avaliacaoService.listarPorAluno(alunoId);
  }

  @GetMapping("/aluno/{alunoId}/ultima")
  public AvaliacaoResponse ultima(@PathVariable Long alunoId) {
    return avaliacaoService.ultimaDoAluno(alunoId);
  }
}
