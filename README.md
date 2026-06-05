# POO-Biblioteca
---

# 📚 Sistema de Biblioteca

Sistema web desenvolvido em Java com Spring Boot para gerenciamento completo de uma biblioteca digital. O projeto permite o cadastro e controle de livros, autores e editoras, com relacionamentos bem definidos entre as entidades e uma API REST totalmente funcional.

## 📖 Sobre o Projeto

O sistema foi desenvolvido seguindo boas práticas de desenvolvimento, com separação em camadas (Controller, Service, Repository e Model), código limpo e documentação completa da API. Os livros possuem relacionamento de composição com autores e editoras, refletindo a estrutura real de uma biblioteca.

## ⚙️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.2** — framework principal
- **Spring Data JPA / Hibernate** — persistência e mapeamento objeto-relacional
- **MySQL** — banco de dados relacional
- **Swagger / OpenAPI (springdoc)** — documentação interativa da API
- **Lombok** — redução de código boilerplate
- **Maven** — gerenciamento de dependências

## 🗂️ Estrutura do Projeto

```
src/main/java/com/biblioteca/
├── config/        → Configuração do Swagger
├── controller/    → Endpoints REST (AutorController, EditoraController, LivroController)
├── service/       → Regras de negócio
├── repository/    → Acesso ao banco de dados (JPA)
└── model/         → Entidades JPA (Autor, Editora, Livro)
```

## 🔗 Endpoints da API

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/autores` | Lista todos os autores |
| POST | `/api/autores` | Cadastra novo autor |
| PUT | `/api/autores/{id}` | Atualiza autor |
| DELETE | `/api/autores/{id}` | Remove autor |
| GET | `/api/editoras` | Lista todas as editoras |
| POST | `/api/editoras` | Cadastra nova editora |
| PUT | `/api/editoras/{id}` | Atualiza editora |
| DELETE | `/api/editoras/{id}` | Remove editora |
| GET | `/api/livros` | Lista todos os livros |
| POST | `/api/livros` | Cadastra novo livro |
| PUT | `/api/livros/{id}` | Atualiza livro |
| DELETE | `/api/livros/{id}` | Remove livro |

## 🚀 Como Executar

**Pré-requisitos:** Java 17+, Maven e MySQL instalados.

**1. Clone o repositório:**
```bash
git clone https://github.com/OliviaLZimmermann/sistema-biblioteca.git
```

**2. Crie o banco de dados:**
```sql
CREATE DATABASE biblioteca;
```

**3. Configure o `application.properties` com suas credenciais:**
```properties
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

**4. Execute o projeto:**
```bash
mvn spring-boot:run
```

**5. Acesse o Swagger UI:**
```
http://localhost:8080/swagger-ui.html
```

## 📌 Observações

- As tabelas são criadas automaticamente pelo Hibernate ao iniciar a aplicação
- O Swagger UI permite testar todos os endpoints diretamente pelo navegador
- Os livros só podem ser cadastrados com um autor e uma editora já existentes no sistema
