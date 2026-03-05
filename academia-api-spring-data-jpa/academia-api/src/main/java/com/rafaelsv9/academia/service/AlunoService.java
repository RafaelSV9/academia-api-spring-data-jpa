package com.rafaelsv9.academia.service;

import com.rafaelsv9.academia.dto.aluno.AlunoResponse;
import com.rafaelsv9.academia.dto.aluno.CreateAlunoRequest;
import com.rafaelsv9.academia.dto.aluno.UpdateAlunoRequest;
import com.rafaelsv9.academia.entity.Aluno;
import com.rafaelsv9.academia.exception.BadRequestException;
import com.rafaelsv9.academia.exception.ResourceNotFoundException;
import com.rafaelsv9.academia.repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunoService {

  private final AlunoRepository alunoRepository;

  @Transactional
  public AlunoResponse criar(CreateAlunoRequest req) {
    alunoRepository.findByCpf(req.cpf()).ifPresent(a -> {
      throw new BadRequestException("CPF já cadastrado.");
    });

    Aluno aluno = Aluno.builder()
        .nome(req.nome())
        .cpf(req.cpf())
        .bairro(req.bairro())
        .dataDeNascimento(req.dataDeNascimento())
        .build();

    aluno = alunoRepository.save(aluno);
    return toResponse(aluno);
  }

  @Transactional(readOnly = true)
  public List<AlunoResponse> listar(String bairro, String nome) {
    var hasBairro = bairro != null && !bairro.isBlank();
    var hasNome = nome != null && !nome.isBlank();

    List<Aluno> alunos;
    if (hasBairro) {
      alunos = alunoRepository.findByBairro(bairro);
    } else if (hasNome) {
      alunos = alunoRepository.findByNomeContainingIgnoreCase(nome);
    } else {
      alunos = alunoRepository.findAll();
    }

    return alunos.stream().map(this::toResponse).toList();
  }

  @Transactional(readOnly = true)
  public AlunoResponse buscar(Long id) {
    return toResponse(getAlunoEntity(id));
  }

  @Transactional
  public AlunoResponse atualizar(Long id, UpdateAlunoRequest req) {
    Aluno aluno = getAlunoEntity(id);
    aluno.setNome(req.nome());
    aluno.setBairro(req.bairro());
    aluno.setDataDeNascimento(req.dataDeNascimento());
    return toResponse(alunoRepository.save(aluno));
  }

  @Transactional
  public void remover(Long id) {
    Aluno aluno = getAlunoEntity(id);
    alunoRepository.delete(aluno);
  }

  @Transactional(readOnly = true)
  public Aluno getAlunoEntity(Long id) {
    return alunoRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado (id=" + id + ")."));
  }

  private AlunoResponse toResponse(Aluno a) {
    Long matriculaId = (a.getMatricula() != null ? a.getMatricula().getId() : null);
    int totalAvaliacoes = (a.getAvaliacoes() != null ? a.getAvaliacoes().size() : 0);

    return new AlunoResponse(
        a.getId(),
        a.getNome(),
        a.getCpf(),
        a.getBairro(),
        a.getDataDeNascimento(),
        matriculaId,
        totalAvaliacoes
    );
  }
}
