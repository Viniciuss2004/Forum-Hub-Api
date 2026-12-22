# 💬 FórumHub API

![CI](https://github.com/Viniciuss2004/Forum-Hub-Api/actions/workflows/ci.yml/badge.svg)

API REST de um fórum de dúvidas, com login por token JWT e gerenciamento de tópicos. Projeto desenvolvido no Challenge Back End da Alura.

**[Testar a API online (Swagger)](https://forum-hub-api.onrender.com/swagger-ui/index.html)**

> A hospedagem é gratuita e pausa a API quando não há acessos. A primeira abertura pode levar de 2 a 3 minutos. Para entrar, use os [usuários de demonstração](#como-usar-a-api).

## Funcionalidades

- Login com e-mail e senha, que devolve um token JWT válido por 4 horas
- Cadastro, listagem paginada, detalhamento, alteração e exclusão de tópicos
- Bloqueio de tópicos repetidos (mesmo título, mensagem, autor e curso)
- Validação dos dados, com mensagens de erro por campo
- Banco de dados versionado com Flyway
- Documentação da API com Swagger

## Segurança

- Rotas de tópicos acessíveis só para usuários autenticados
- Só o autor pode alterar ou excluir o próprio tópico, e o autor é sempre o usuário do token
- Senhas armazenadas com hash BCrypt
- Mesma resposta para e-mail inexistente e senha errada, para não revelar quem tem conta
- Bloqueio do login por IP durante até 15 minutos após 5 falhas
- Chave JWT obrigatória, com no mínimo 32 caracteres, lida de variável de ambiente
- E-mail e senha dos autores não aparecem nas respostas

## Tecnologias

- Java 17 e Spring Boot 3
- Spring Security e JWT (java-jwt)
- Spring Data JPA e Bean Validation
- MySQL e Flyway
- springdoc-openapi (Swagger UI)
- JUnit 5, MockMvc e H2 nos testes
- Docker, Docker Compose e GitHub Actions
- Deploy na Render, com banco TiDB Cloud (compatível com MySQL)
- Lombok e Maven

## Rotas

| Método | Rota | Descrição | Precisa de token |
| --- | --- | --- | --- |
| `POST` | `/login` | Autentica e devolve o token | Não |
| `POST` | `/topicos` | Cadastra um tópico | Sim |
| `GET` | `/topicos` | Lista os tópicos com paginação | Sim |
| `GET` | `/topicos/{id}` | Detalha um tópico | Sim |
| `PUT` | `/topicos/{id}` | Altera um tópico (só o autor) | Sim |
| `DELETE` | `/topicos/{id}` | Exclui um tópico (só o autor) | Sim |

## Como executar com Docker

A forma mais simples: sobe a API e o MySQL juntos, já com dados de demonstração.

1. Clone o repositório:

   ```bash
   git clone https://github.com/Viniciuss2004/Forum-Hub-Api.git
   cd Forum-Hub-Api
   ```

2. Crie um arquivo `.env` na raiz do projeto, com valores seus:

   ```properties
   DB_PASSWORD=escolha-uma-senha
   JWT_SECRET=escolha-um-texto-aleatorio-com-32-caracteres-ou-mais
   ```

3. Suba os containers:

   ```bash
   docker compose up --build
   ```

A API fica em `http://localhost:8080`, e a documentação em `http://localhost:8080/swagger-ui/index.html`.

## Como executar sem Docker

**Pré-requisitos:** Java 17 ou superior e MySQL.

1. Clone o repositório:

   ```bash
   git clone https://github.com/Viniciuss2004/Forum-Hub-Api.git
   cd Forum-Hub-Api
   ```

2. Defina as variáveis de ambiente. Todas são obrigatórias:

   | Variável | Descrição | Exemplo |
   | --- | --- | --- |
   | `DB_URL_MYSQL` | URL do banco | `jdbc:mysql://localhost:3306/forum_api?createDatabaseIfNotExist=true` |
   | `DB_USER_MYSQL` | Usuário do banco | `root` |
   | `DB_PASSWORD` | Senha do banco | |
   | `JWT_SECRET` | Chave que assina os tokens. Use um texto aleatório com pelo menos 32 caracteres | |

3. Inicie a aplicação. O Flyway cria as tabelas na primeira execução:

   ```bash
   ./mvnw spring-boot:run
   ```

A API fica em `http://localhost:8080`, e a documentação em `http://localhost:8080/swagger-ui/index.html`.

## Testes automatizados

Os testes usam um banco em memória, então não precisam de MySQL nem de variáveis de ambiente:

```bash
./mvnw test
```

Eles cobrem login, validação do token, permissões do autor e proteção dos dados dos usuários. A cada push, o GitHub Actions roda esses testes, monta a imagem Docker e testa a API com MySQL e TiDB.

## Como usar a API

A API ainda não tem cadastro de usuários e cursos. O Docker Compose já inclui os dados de demonstração. Sem Docker, inclua-os com esta variável de ambiente:

```properties
SPRING_FLYWAY_LOCATIONS=classpath:db/migration,classpath:db/demo
```

| Usuário | Senha |
| --- | --- |
| `ana@forum.dev` | `forum123` |
| `bia@forum.dev` | `forum123` |

Com os dois usuários, dá para ver que um não consegue alterar o tópico do outro. No Swagger, faça o login, copie o token e cole em **Authorize**.

Faça o login:

```http
POST /login
Content-Type: application/json

{ "email": "ana@forum.dev", "senha": "forum123" }
```

Use o token recebido nas outras rotas:

```http
POST /topicos
Authorization: Bearer <token>
Content-Type: application/json

{
  "titulo": "Dúvida sobre Spring Security",
  "mensagem": "Como configurar um filtro de autenticação?",
  "curso_id": 1
}
```

## Próximas melhorias

- Cadastro de usuários e cursos pela API
- Renovação e revogação de tokens

## Autor

Vinicius de Andrade Custódio · [LinkedIn](https://www.linkedin.com/in/vinicius-de-andrade) · [GitHub](https://github.com/Viniciuss2004)
