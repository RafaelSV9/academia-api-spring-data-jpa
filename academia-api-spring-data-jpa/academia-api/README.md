# Academia API (Spring Boot + Spring Data JPA)

API REST para gerenciamento de **Alunos**, **Matrículas** e **Avaliações Físicas**, com foco em ORM usando **Spring Data JPA** e **PostgreSQL**.

## Stack
- Java 21
- Spring Boot (Web + Data JPA + Validation)
- PostgreSQL
- Lombok
- Maven

## Como rodar (rápido)
### 1) Subir o PostgreSQL com Docker
```bash
docker compose up -d
```

### 2) Rodar a API
```bash
mvn spring-boot:run
```

A API sobe em: `http://localhost:8080`

## Endpoints principais

### Alunos
- `POST /alunos` cria aluno
- `GET /alunos` lista (filtros opcionais: `bairro`, `nome`)
- `GET /alunos/{id}` detalha
- `PUT /alunos/{id}` atualiza
- `DELETE /alunos/{id}` remove

### Matrículas
- `POST /matriculas` cria matrícula para um aluno
- `GET /matriculas` lista
- `GET /matriculas/aluno/{alunoId}` matrícula do aluno

### Avaliações Físicas
- `POST /avaliacoes` cria avaliação para um aluno
- `GET /avaliacoes` lista
- `GET /avaliacoes/aluno/{alunoId}` lista do aluno
- `GET /avaliacoes/aluno/{alunoId}/ultima` última avaliação do aluno

## Payloads (exemplos)

### Criar aluno
`POST /alunos`
```json
{
  "nome": "Rafael Vicente",
  "cpf": "12345678901",
  "bairro": "Centro",
  "dataDeNascimento": "1998-01-20"
}
```

### Criar matrícula
`POST /matriculas`
```json
{
  "alunoId": 1
}
```

### Criar avaliação
`POST /avaliacoes`
```json
{
  "alunoId": 1,
  "peso": 79.5,
  "altura": 1.78
}
```

## Observações
- A API usa DTOs para evitar loop de serialização com relacionamentos JPA.
- IMC é calculado na resposta da avaliação (não é armazenado no banco).
- `open-in-view` está desativado (melhor prática pra evitar “surpresas” em produção).
