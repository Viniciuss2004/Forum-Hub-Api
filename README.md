# 💬 FórumHub API

API REST de um fórum de dúvidas, com login por token JWT e gerenciamento de tópicos. Projeto desenvolvido no Challenge Back End da Alura.

## Funcionalidades

- Login com e-mail e senha, que devolve um token JWT válido por 4 horas
- Rotas de tópicos acessíveis só para usuários autenticados
- Cadastro, listagem paginada, detalhamento, alteração e exclusão de tópicos
- Bloqueio de tópicos repetidos (mesmo título, mensagem, autor e curso)
- Validação dos dados, com mensagens de erro por campo
- Senhas armazenadas com hash BCrypt
- Banco de dados versionado com Flyway
- Documentação da API com Swagger

## Tecnologias

- Java 17 e Spring Boot 3
- Spring Security e JWT (java-jwt)
- Spring Data JPA e Bean Validation
- MySQL e Flyway
- springdoc-openapi (Swagger UI)
- Lombok e Maven

## Rotas

| Método | Rota | Descrição | Precisa de token |
| --- | --- | --- | --- |
| `POST` | `/login` | Autentica e devolve o token | Não |
| `POST` | `/topicos` | Cadastra um tópico | Sim |
| `GET` | `/topicos` | Lista os tópicos com paginação | Sim |
| `GET` | `/topicos/{id}` | Detalha um tópico | Sim |
| `PUT` | `/topicos/{id}` | Altera um tópico | Sim |
| `DELETE` | `/topicos/{id}` | Exclui um tópico | Sim |

## Como executar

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
   | `JWT_SECRET` | Chave que assina os tokens. Use um texto longo e aleatório | |

3. Inicie a aplicação. O Flyway cria as tabelas na primeira execução:

   ```bash
   ./mvnw spring-boot:run
   ```

A API fica em `http://localhost:8080`, e a documentação em `http://localhost:8080/swagger-ui/index.html`.

## Como testar

A API ainda não tem cadastro de usuários e cursos, então insira os primeiros direto no banco. O usuário abaixo é só para testes locais, com a senha `forum123`:

```sql
INSERT INTO usuario (nome, email, senha)
VALUES ('Ana', 'ana@forum.dev', '$2a$10$OP0UKGmfNojHUDsT1Nb9vexhfWrSrq8AEKJZ/oNuJ0XjnosovpuKq');

INSERT INTO curso (nome, categoria) VALUES ('Spring Boot', 'TECNOLOGIA');
```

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
  "autor_id": 1,
  "curso_id": 1
}
```

## Próximas melhorias

- Cadastro de usuários e cursos pela API
- Testes automatizados

## Autor

Vinicius de Andrade Custódio · [LinkedIn](https://www.linkedin.com/in/vinicius-de-andrade) · [GitHub](https://github.com/Viniciuss2004)
