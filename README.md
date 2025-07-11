# FórumHub - Challenge Back End

## Visão Geral

Bem-vindo ao nosso mais recente desafio **Challenge Back End**!

Um fórum é um espaço onde todos os participantes de uma plataforma podem colocar suas perguntas sobre determinados assuntos. Aqui na Alura, alunos e alunas utilizam o fórum para tirar dúvidas sobre os cursos e projetos em que estão envolvidos. Este ambiente é cheio de aprendizagem e colaboração entre alunos, professores e moderadores.

## Objetivo do Projeto

Já sabemos para que serve o fórum e como ele se apresenta visualmente, mas você sabe como ele funciona por trás dos panos?  
Onde são armazenadas as informações? Como os dados são tratados para relacionar um tópico com uma resposta, ou como os usuários se relacionam com as respostas de um tópico?

Neste desafio, chamado **FórumHub**, replicamos esse processo no nível do back end. Para isso, desenvolvemos uma **API REST** usando o framework **Spring Boot**.

## Funcionalidades Implementadas

Nossa API é focada na gestão de **tópicos** e permite que os usuários:

- Criem um novo tópico;
- Visualizem todos os tópicos cadastrados;
- Visualizem um tópico específico por ID;
- Atualizem um tópico existente;
- Excluam um tópico.

Essas operações correspondem ao conceito clássico de **CRUD** (CREATE, READ, UPDATE, DELETE), mas com implementação completa e seguindo as melhores práticas REST.

## Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- Banco de dados relacional MySQL
- Bean Validation (Jakarta Validation)
- Segurança (autenticação e autorização)
- Maven para gerenciamento de dependências

## Diferenciais do Projeto

- Rotas da API implementadas seguindo o padrão REST;
- Validações robustas conforme as regras de negócio definidas;
- Persistência dos dados usando banco relacional;
- Implementação de serviço de autenticação e autorização para restringir o acesso.
