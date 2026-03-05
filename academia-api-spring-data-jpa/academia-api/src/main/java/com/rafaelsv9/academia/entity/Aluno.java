package com.rafaelsv9.academia.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "alunos", uniqueConstraints = {
    @UniqueConstraint(name = "uk_aluno_cpf", columnNames = "cpf")
})
public class Aluno {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 120)
  private String nome;

  @Column(nullable = false, length = 11)
  private String cpf;

  @Column(nullable = false, length = 80)
  private String bairro;

  @Column(name = "data_nascimento", nullable = false)
  private LocalDate dataDeNascimento;

  @OneToOne(mappedBy = "aluno", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  private Matricula matricula;

  @OneToMany(mappedBy = "aluno", cascade = CascadeType.ALL, orphanRemoval = true)
  @OrderBy("dataDaAvaliacao DESC")
  private List<AvaliacaoFisica> avaliacoes = new ArrayList<>();
}
