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
@Table(name = "matriculas", uniqueConstraints = {
    @UniqueConstraint(name = "uk_matricula_aluno", columnNames = "aluno_id")
})
public class Matricula {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @OneToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "aluno_id", nullable = false)
  private Aluno aluno;

  @Column(name = "data_matricula", nullable = false)
  private LocalDateTime dataDaMatricula;
}
