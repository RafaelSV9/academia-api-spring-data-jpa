package com.rafaelsv9.academia.service;

import com.rafaelsv9.academia.dto.avaliacao.AvaliacaoResponse;
import com.rafaelsv9.academia.dto.avaliacao.CreateAvaliacaoRequest;
import com.rafaelsv9.academia.entity.AvaliacaoFisica;
import com.rafaelsv9.academia.exception.ResourceNotFoundException;
import com.rafaelsv9.academia.repository.AvaliacaoFisicaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AvaliacaoFisicaService {

  private final AvaliacaoFisicaRepository avaliacaoRepository;
  private final AlunoService alunoService;

  @Transactional
  public AvaliacaoResponse criar(CreateAvaliacaoRequest req) {
    var aluno = alunoService.getAlunoEntity(req.alunoId());

    AvaliacaoFisica a = AvaliacaoFisica.builder()
        .aluno(aluno)
        .dataDaAvaliacao(LocalDateTime.now())
        .peso(req.peso())
        .altura(req.altura())
        .build();

    a = avaliacaoRepository.save(a);
    return toResponse(a);
  }

  @Transactional(readOnly = true)
  public List<AvaliacaoResponse> listar() {
    return avaliacaoRepository.findAll().stream().map(this::toResponse).toList();
  }

  @Transactional(readOnly = true)
  public List<AvaliacaoResponse> listarPorAluno(Long alunoId) {
    alunoService.getAlunoEntity(alunoId);
    return avaliacaoRepository.findByAlunoIdOrderByDataDaAvaliacaoDesc(alunoId)
        .stream().map(this::toResponse).toList();
  }

  @Transactional(readOnly = true)
  public AvaliacaoResponse ultimaDoAluno(Long alunoId) {
    alunoService.getAlunoEntity(alunoId);

    var a = avaliacaoRepository.findTopByAlunoIdOrderByDataDaAvaliacaoDesc(alunoId)
        .orElseThrow(() -> new ResourceNotFoundException("Nenhuma avaliação encontrada para alunoId=" + alunoId));

    return toResponse(a);
  }

  private AvaliacaoResponse toResponse(AvaliacaoFisica a) {
    double imc = a.getPeso() / (a.getAltura() * a.getAltura());
    double imc2 = Math.round(imc * 100.0) / 100.0;

    return new AvaliacaoResponse(
        a.getId(),
        a.getAluno().getId(),
        a.getDataDaAvaliacao(),
        a.getPeso(),
        a.getAltura(),
        imc2
    );
  }
}
