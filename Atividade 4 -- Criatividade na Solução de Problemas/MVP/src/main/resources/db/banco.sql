-- Database: gerenciador-controle-entrada-visitantes

-- DROP DATABASE IF EXISTS "gerenciador-controle-entrada-visitantes";

CREATE DATABASE "gerenciador-controle-entrada-visitantes"
    WITH
    OWNER = postgres
    ENCODING = 'UTF8'
    LC_COLLATE = 'en_US.utf8'
    LC_CTYPE = 'en_US.utf8'
    LOCALE_PROVIDER = 'libc'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1
    IS_TEMPLATE = False;

create table usuario(
	id bigint generated always as identity primary key,
	nome varchar(100) not null,
	email varchar(100) not null,
	telefone varchar(20) null,
	senha BYTEA  not null
);

create table visitante(
	id bigint generated always as identity primary key,
	nome varchar(100) not null,
	rg varchar(20) not null,
	cpf varchar(11) not null,
	cidade varchar(100) not null,
	estado varchar(100) not null,
	email varchar(100) not null,
	senha BYTEA not null,
	parentesco varchar(20) not null,
	data_nascimento timestamp default current_timestamp,
	criado_em timestamp default current_timestamp,
	atualizado_em timestamp default current_timestamp,
	apagado boolean default FALSE

);

create table solicitacao_entrada(
	id bigint generated always as identity primary key,
	nome_interno varchar(100) not null,
	motivo varchar(100) not null,
	data_pedido timestamp default current_timestamp,
	entrada timestamp default current_timestamp,
	saida timestamp default current_timestamp,
	status varchar(20) default 'AGUARDANDO_RETORNO',
	usuario_id bigint null,
	visitante_id bigint null,
	constraint fk_usuario foreign key (usuario_id) references usuario(id),
	constraint fk_visitante foreign key (usuario_id) references visitante(id)
);
