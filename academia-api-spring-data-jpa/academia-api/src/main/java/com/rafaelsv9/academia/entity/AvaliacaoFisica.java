package com.rafaelsv9.academia.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "avaliacoes_fisicas")
public class AvaliacaoFisica {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "aluno_id", nullable = false)
  private Aluno aluno;

  @Column(name = "data_avaliacao", nullable = false)
  private LocalDateTime dataDaAvaliacao;

  @Column(nullable = false)
  private Double peso;

  @Column(nullable = false)
  private Double altura;
}
