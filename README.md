# Fórum Hub API

Bem-vindo ao **Fórum Hub**, uma API REST desenvolvida usando Spring Boot 3 para simular as funcionalidades de um fórum de discussão, onde usuários podem criar, listar, atualizar e deletar tópicos!  

Este repositório contém a implementação do **Projeto Final do Curso de Backend da formação ONE (Oracle Next Education em parceria com a Alura)**.

## 🚀 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.2+**
- **Spring Data JPA** (Hibernate)
- **Spring Security** (Autenticação Stateless)
- **Java JWT (Auth0)** (Geração e validação de tokens Bearer)
- **Flyway** (Migrations de banco de dados para versionamento)
- **H2 Database** (para testes em memória e desenvolvimento rápido)
- **Lombok**

## 🏗️ Arquitetura e Padrões Aplicados

A arquitetura do projeto foi desenvolvida focando nos princípios de Clean Code, SOLID e Extreme Programming (TDD), utilizando Domain-Driven Design (DDD) para a separação rigorosa em camadas:
- **`domain`**: Entidades core da aplicação (`Topic`, `User`, `Course`), Repositórios (Ports) e Exceptions de Negócio. Nenhuma lógica técnica vaza para cá.
- **`application`**: Casos de uso e lógica de negócio (`TopicService`, `AuthService`) orquestrando a lógica e garantindo as restrições e invariantes.
- **`infrastructure`**: Segurança (JWT Filters, Spring Security Configurations), Handlers Globais para o Spring.
- **`presentation`**: Controllers REST recebendo DTOs (Records) do Java, garantindo imutabilidade.

## ⚙️ Regras de Negócio

- Acesso a tópicos e postagem restrita a usuários cadastrados e autenticados (JWT válido).
- Entidades vinculadas: cada tópico é estritamente associado a um **Autor e Curso**.
- Autoridade de Deleção/Edição: Apenas o próprio criador (autor) do tópico é autorizado a atualizá-lo ou excluí-lo. O não cumprimento retoma `403 Forbidden`.

## 📌 Principais Rotas e Endpoints

Base URL Padrão: `http://localhost:8080`

### 🔒 Autenticação
- `POST /login` -> Recebe credenciais de usuário (email e senha), validando no banco e retornando Token JWT para Sessões Stateless.

### 📚 Tópicos
***Atenção:** Todas as rotas (exceto /login) necessitam envio do Header `Authorization: Bearer <SEU_TOKEN>`*

- `POST /topics` - Criação 
  - Exemplo Body: `{ "title": "Dúvida API", "message": "Como usar ControllerAdvice?", "courseName": "Spring Boot" }`
- `GET /topics` - Listagem dos registros, ordenação `createdAt` ascendente opcional (Usa Paginação Spring).
- `GET /topics/{id}` - Retorna os detalhes da ID.
- `PUT /topics/{id}` - Atualização parcial de Tópico (se for o próprio autor logado).
- `DELETE /topics/{id}` - Remoção permanente (Se for o próprio autor logado).

## 🛠️ Como Executar Localmente

1. Abra o projeto na sua IDE preferida ou acesse com o terminal.
2. Certifique-se de possuir o Java 21+ instalado.
3. Para compilar e executar o servidor web com Tomcat, rode (na raiz):

```bash
mvn spring-boot:run
```
*(Ou execute pelo botão Run da sua IDE através de `ApiApplication`)*

O banco H2 configurado em memória fará a execução automática do Flow/Migration no primeiro boot criando o banco relacional e populando sua estrutura para testes (via `flyway`).

_Você precisará garantir dados de um usuário e curso inicial testando o JWT (pode-se acoplar o banco H2 Web-Console via URL/Properties pra fácil manipulação dos DML de mock local usando a url `http://localhost:8080/h2-console`)._
