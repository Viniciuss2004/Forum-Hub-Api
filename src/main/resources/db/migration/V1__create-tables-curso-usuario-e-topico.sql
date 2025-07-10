CREATE TABLE curso (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       nome VARCHAR(100) NOT NULL,
                       categoria VARCHAR(100) NOT NULL
);

CREATE TABLE usuario (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         nome VARCHAR(100) NOT NULL,
                         email VARCHAR(100) UNIQUE NOT NULL,
                         senha VARCHAR(255) NOT NULL
);

CREATE TABLE topico (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        titulo VARCHAR(255) NOT NULL,
                        mensagem TEXT NOT NULL,
                        data_criacao DATETIME DEFAULT CURRENT_TIMESTAMP,
                        status VARCHAR(50) NOT NULL,

                        autor_id INT NOT NULL,
                        curso_id INT NOT NULL,

                        CONSTRAINT fk_topico_autor FOREIGN KEY (autor_id) REFERENCES usuario(id),
                        CONSTRAINT fk_topico_curso FOREIGN KEY (curso_id) REFERENCES curso(id)
);
