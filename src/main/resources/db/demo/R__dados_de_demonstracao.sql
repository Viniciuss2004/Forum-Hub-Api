-- Dados fictícios, carregados só quando db/demo está em SPRING_FLYWAY_LOCATIONS.
-- A senha dos dois usuários é forum123.
INSERT INTO usuario (nome, email, senha)
SELECT 'Ana', 'ana@forum.dev', '$2a$10$OP0UKGmfNojHUDsT1Nb9vexhfWrSrq8AEKJZ/oNuJ0XjnosovpuKq' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM usuario WHERE email = 'ana@forum.dev');

INSERT INTO usuario (nome, email, senha)
SELECT 'Bia', 'bia@forum.dev', '$2a$10$OP0UKGmfNojHUDsT1Nb9vexhfWrSrq8AEKJZ/oNuJ0XjnosovpuKq' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM usuario WHERE email = 'bia@forum.dev');

INSERT INTO curso (nome, categoria)
SELECT 'Spring Boot', 'TECNOLOGIA' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM curso WHERE nome = 'Spring Boot');

INSERT INTO topico (titulo, mensagem, status, autor_id, curso_id)
SELECT 'Dúvida sobre Spring Security', 'Como configurar um filtro de autenticação?', 'PENDENTE', u.id, c.id
FROM usuario u, curso c
WHERE u.email = 'ana@forum.dev' AND c.nome = 'Spring Boot'
  AND NOT EXISTS (SELECT 1 FROM topico WHERE titulo = 'Dúvida sobre Spring Security');
