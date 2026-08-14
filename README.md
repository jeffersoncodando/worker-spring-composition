# Worker - Composição com Spring Boot

Projeto desenvolvido acompanhando uma **live do Prof. Nélio Alves** (Curso de Java Completo), onde ele demonstra um exercício de **Composição** aplicado com Spring Boot e Spring Data JPA.

> ⚠️ **Nota honesta sobre este projeto:** eu ainda não cursei o módulo de Spring Boot do curso. Esse projeto foi feito acompanhando a live em tempo real. Tenho entendimento sólido da parte de **Composição** (`Worker` <-> `HourContract`), que é conceito de POO que já pratiquei bastante. As partes de Spring Boot, Spring Data JPA e injeção de dependência ainda estão em fase de familiarização e serão revisadas com mais profundidade quando eu chegar oficialmente nesse módulo da trilha.

## 🎯 Objetivo

Modelar um sistema simples de trabalhadores (`Worker`), onde cada trabalhador pode ter vários contratos de hora (`HourContract`) associados, aplicando o conceito de **Composição**: o `Worker` é responsável por gerenciar seus próprios contratos através dos métodos `addContract()` e `removeContract()`.

## 🛠️ Tecnologias

- Java
- Spring Boot
- Spring Data JPA
- H2 Database (banco em memória)
- Maven

## 📂 Estrutura do projeto

- `entities` — `Worker`, `Department`, `HourContract`, `WorkerLevel`
- `repositories` — `WorkerRepository`, `DepartmentRepository`
- `controller` — `WorkerController`, endpoint REST para consultar dados de trabalhadores
- `dto` — `WorkerIncomeDTO`, usado para expor dados calculados sem vazar a entidade JPA
- `config` — `SeedingConfig`, popula o banco H2 com dados iniciais ao subir a aplicação

## ✅ O que eu entendi bem

- **Composição**: como o `Worker` gerencia sua própria lista de `HourContract`, mantendo os dois lados da relação sincronizados
- A diferença entre composição e simples associação

## 📖 O que ainda estou estudando

- Como o Spring Data JPA gerencia entidades e cascata de persistência (`CascadeType`)
- O papel das anotações (`@Entity`, `@OneToMany`, `@ManyToOne`, etc.)
- Injeção de dependência e o ciclo de vida de um bean Spring
- Como o `@Transactional` mantém a sessão de persistência aberta

## ▶️ Como rodar o projeto

1. Clone o repositório:
   ```bash
   git clone https://github.com/jeffersoncodando/worker-spring-composition.git
   ```
2. Na raiz do projeto, rode:
   ```bash
   ./mvnw spring-boot:run
   ```
3. A aplicação sobe com um banco H2 em memória, já populado com dados de exemplo (`SeedingConfig`).

## 👤 Autor

**Jefferson Fernando**
[LinkedIn](https://www.linkedin.com/in/jefferson-fernando-a16941142/) · [GitHub](https://github.com/jeffersoncodando)