CREATE DATABASE login;
USE login;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) not NULL,
    login VARCHAR(50) UNIQUE not,
    senha VARCHAR(50) not NULL
);

INSERT INTO usuarios (nome, login, senha)
VALUES ('Vitor Arruda', 'vitor', '1234');
