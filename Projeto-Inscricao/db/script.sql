create database inscricao;
use inscricao;

create table usuario (
    id_usuario int auto_increment primary key,
    nome_completo varchar(255) not null,
    email varchar(100) unique not null,
    telefone varchar(20),
    idade int,
    genero enum('Masculino', 'Feminino', 'Outro'),
    cidade varchar(100),
    estado char(2),
    curso_interesse varchar(100)
);
