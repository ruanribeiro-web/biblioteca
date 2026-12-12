# Arquitetura do Sistema – Biblioteca Digital

Sistema web para gerenciar livros, leitores e empréstimos de uma biblioteca, desenvolvido com **Spring Boot**, **Thymeleaf** e **MySQL**.

## 1. Diagrama da arquitetura

```mermaid
flowchart LR
    U([Usuário<br/>Admin ou Leitor]) -->|HTTP| S
    V -->|página HTML| U

    subgraph APP[Aplicação Spring Boot]
        direction LR
        S[Spring Security<br/>login e perfis]
        C[Controllers<br/>Livros, Leitores,<br/>Empréstimos, Login, Index]
        V[Views Thymeleaf<br/>templates HTML]
        R[Repositories<br/>Spring Data JPA]
        M[Models<br/>Livro, Leitor, Emprestimo]
        S --> C
        C --> V
        C --> R
        R --- M
    end

    R -->|JPA/Hibernate<br/>SQL| DB[(MySQL<br/>banco biblioteca)]
```

Fluxo resumido: o navegador envia uma requisição, o **Spring Security** verifica login e perfil, o **Controller** trata a requisição, usa o **Repository** para ler ou gravar no **MySQL** e devolve uma **View Thymeleaf** com a página pronta.

## 2. Componentes e responsabilidades

| Componente | Responsabilidade | Comunica com |
|---|---|---|
| **Views (Thymeleaf)** | Telas em HTML: login, lista e formulário de livros, leitores e empréstimos, menu e página inicial. | Recebem dados dos Controllers |
| **Controllers** | Recebem as requisições e aplicam as regras do sistema. `LivrosController` (cadastro, edição, remoção e busca por título/autor), `LeitoresController` (cadastro de leitores), `EmprestimosController` (registra empréstimo, marca o livro como indisponível e, na devolução, volta a disponível), `LoginController` e `indexController`. | Views, Repositories |
| **Repositories** | Acesso ao banco via Spring Data JPA (`LivroRepository`, `LeitorRepository`, `EmprestimoRepository`), com consultas como busca por título/autor, livros disponíveis e empréstimos não devolvidos. | Models, MySQL |
| **Models (entidades)** | Representam os dados: `Livro`, `Leitor` (com `Perfil` ADMIN ou LEITOR) e `Emprestimo`, que liga um leitor a um livro. Cada entidade vira uma tabela. | Repositories |
| **Segurança (config)** | `SecurityConfig` define as regras de acesso, `UsuarioDetailsService` carrega o usuário pelo e-mail, senhas com BCrypt e `CriadorAdmin` cria o administrador inicial. | Controllers, banco (via LeitorRepository) |
| **Banco MySQL** | Armazena as tabelas `livro`, `leitor` e `emprestimo`, com chaves estrangeiras em `emprestimo`. | Repositories |

### Controle de acesso

- Público: página inicial e login.
- **Leitor e Admin**: consultar a lista de livros.
- **Somente Admin**: cadastrar, editar e remover livros, gerenciar leitores e registrar empréstimos e devoluções.

## 3. Padrão arquitetural e justificativa

O projeto adota **MVC (Model-View-Controller)** sobre uma **arquitetura em camadas** (apresentação, controle, acesso a dados e banco):

- **Model**: classes em `models/` mapeadas para tabelas.
- **View**: templates Thymeleaf em `resources/templates/`.
- **Controller**: classes em `controllers/`.
- **Repository**: camada de acesso a dados, separada dos controllers.

**Justificativa:** o Spring Boot já organiza o projeto nesse formato, o que separa responsabilidades, facilita dividir o trabalho entre os integrantes, permite trocar o banco ou as telas sem reescrever o resto e mantém a segurança centralizada em um só lugar.

## 4. Tecnologias

Java 17, Spring Boot (Web MVC, Data JPA, Security, Validation), Thymeleaf, MySQL, Maven.

## 5. Como executar

1. Criar o banco `biblioteca` no MySQL (o arquivo `biblioteca.sql` na raiz pode ser importado, ou as tabelas são criadas automaticamente pelo JPA).
2. Ajustar usuário e senha do banco em `src/main/resources/application.properties`.
3. Rodar com `./mvnw spring-boot:run` e acessar `http://localhost:8080`.
