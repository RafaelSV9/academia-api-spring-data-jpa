package com.rafaelsv9.academia.controller;

import com.rafaelsv9.academia.dto.aluno.AlunoResponse;
import com.rafaelsv9.academia.dto.aluno.CreateAlunoRequest;
import com.rafaelsv9.academia.dto.aluno.UpdateAlunoRequest;
import com.rafaelsv9.academia.service.AlunoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
public class AlunoController {

  private final AlunoService alunoService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public AlunoResponse criar(@Valid @RequestBody CreateAlunoRequest req) {
    return alunoService.criar(req);
  }

  @GetMapping
  public List<AlunoResponse> listar(
      @RequestParam(required = false) String bairro,
      @RequestParam(required = false) String nome
  ) {
    return alunoService.listar(bairro, nome);
  }

  @GetMapping("/{id}")
  public AlunoResponse buscar(@PathVariable Long id) {
    return alunoService.buscar(id);
  }

  @PutMapping("/{id}")
  public AlunoResponse atualizar(@PathVariable Long id, @Valid @RequestBody UpdateAlunoRequest req) {
    return alunoService.atualizar(id, req);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void remover(@PathVariable Long id) {
    alunoService.remover(id);
  }
}
