-- Database: sistema-de-cursos

-- DROP DATABASE IF EXISTS "sistema-de-cursos";

CREATE DATABASE "sistema-de-cursos"
    WITH
    OWNER = postgres
    ENCODING = 'UTF8'
    LC_COLLATE = 'en_US.utf8'
    LC_CTYPE = 'en_US.utf8'
    LOCALE_PROVIDER = 'libc'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1
    IS_TEMPLATE = False;

COMMENT ON DATABASE "sistema-de-cursos"
    IS 'banco feito para atividade 3 do teste técnico para a vaga.';

create table alunos(
	id bigint generated always as identity primary key,
  	nome       varchar(100) not null,
    email      varchar(100) unique not null,
    criado_em  timestamp default current_timestamp,
	status	varchar(30) not null default 'ATIVO'
);

create table cursos(
	id bigint generated always as identity primary key,
	nome varchar(100) not null,
	descricao text,
	carga_horario int not null,
	data_criacao timestamp default current_timestamp,
	status varchar(30) not null default 'ATIVO'
);

create table matriculas(
 	id bigint generated always as identity primary key,
    aluno_id bigint not null,
    curso_id bigint not null,
    data_matricula timestamp default current_timestamp,
    status varchar(20) default 'ATIVA',
    constraint fk_aluno foreign key (aluno_id) references alunos(id),
    constraint fk_curso foreign key (curso_id) references cursos(id),
    constraint uk_aluno_curso unique (aluno_id, curso_id) 
);

 -- inserindo dados dos alunos.
insert into alunos(nome,email,criado_em,status) 
values 
('Pedro Alves','pedro.alves@gmail.com',default, 'ATIVO'),
('Vinicius Campos','vinicius.campos@gmail.com',default,'ATIVO'),
('Rogerio Silva','rogerio.silva098@gmail.com',default,'ATIVO'),
('Mariana Basaglia', 'mariana.basaglia6758@gmail.com',default,'ATIVO'),
('Jose Pedro Antonio','jose.anto@gmail.com',default,'ATIVO');


insert into alunos(nome,email,criado_em,status) 
values 
('Monica Silva','monica.silva@gmail.com',default,'ATIVO'),
('Pablo Souza','pablo.souza@gmail.com',default,'ATIVO');

-- olhando se os dados foram inseridos corretamente.
select * from "alunos";

-- inserindo dados dos cursos.

insert into cursos(nome,descricao,carga_horario,data_cricao,status)
values
('Técnico em Informática','Montagem manutenção de computadores, gerenciamento de banco de dados , Adobe Photoshop', 70,default,'ATIVO'),
('Técnico em Edição Video/Audio', 'Edição, manipulção de video, Adobe photoshop , Manipulação de Audio',36,default,'ATIVO'),
('Técnico em Decoração de unhas', 'Profissional especializado em cuidados estéticos das unhas, realizando técnicas de esmaltação, alongamento, decoração artística e design, sempre prezando pela saúde, beleza e bem-estar das mãos e pés.',36,'2025-09-01 13:30:00','ATIVO'),
('Técnico em Maquiador', 'Profissional especializado em técnicas de maquiagem para diferentes ocasiões, valorizando a beleza e estilo do cliente, utilizando produtos e ferramentas adequados, com atenção à higiene e estética.',160,'2025-09-01 13:30:00','ATIVO'),
('Técnico em Planejamento, Programação e Controle de Produção', 'Profissional responsável pelo planejamento, programação e controle da produção, garantindo a eficiência dos processos, cumprimento de prazos, otimização de recursos e integração entre setores para atender à demanda de forma organizada e produtiva.',36,'2025-07-15 09:25:00','ATIVO');


insert into cursos(nome,descricao,carga_horario,data_cricao,status)
values 
('Programação em Java', 'Curso básico de Java com orientação a objetos', 40, '2025-09-05 10:00:00', 'ATIVO'),
('Banco de Dados PostgreSQL', 'Aprenda a criar e gerenciar bancos de dados PostgreSQL', 35, '2025-09-05 11:00:00', 'ATIVO'),
('Front-end com React', 'Desenvolvimento web moderno com React e JavaScript', 50, '2025-09-05 12:00:00', 'ATIVO'),
('Excel Avançado', 'Curso de Excel com fórmulas, gráficos e dashboards', 25, '2025-09-05 13:00:00', 'INATIVO'),
('Design Gráfico com Photoshop', 'Criação de artes digitais e edição de imagens', 30, '2025-09-05 14:00:00', 'ATIVO');

-- verificando os dados.

select * from "cursos";

insert into matriculas(aluno_id,curso_id,data_matricula,status) 
values 
(1,1,default,'ATIVO'),
(1,2,default,'ATIVO'),
(2,1,default,'CANCELADA'),
(2,2,default,'ATIVO'),
(3,5,default,'ATIVO'),
(4,3,default,'ATIVO'),
(4,4,default,'ATIVO'),
(5,3,default,'ATIVO'),
(5,4,default,'ATIVO');

select * from matriculas;

insert into matriculas(aluno_id,curso_id,data_matricula,status)
values
(1,6,default,'ATIVO'),
(1,7,default,'ATIVO'),
(5,9,default,'ATIVO'),
(2,10,default,'ATIVO');


--  Cursos sem alunos matriculados.

select 
	cs.nome, 
	cs.descricao,
	cs.carga_horario
from 
	cursos as cs
left join 
	matriculas as mat
		on mat.curso_id = cs.id
where mat.curso_id is null; 


--  alunos não matriculados em cursos.

select 
	al.id as "codigo aluno", 
	al.nome as "nome aluno", 
	al.email as "email aluno" 
from 
	alunos as al
left join 
	matriculas as mat
		on mat.aluno_id = al.id
where mat.aluno_id is null;

-- Alunos matriculados em mais de um curso

select 
	al.id as "codigo do aluno", 
	al.nome as "nome do aluno", 
	count(mat.curso_id) as "total de cursos"
from 
	alunos as al
join 
	matriculas mat
    on al.id = mat.aluno_id
group by 
	al.id, al.nome
having count(mat.curso_id) > 1;

-- Os 5 cursos com mais alunos.

select 
	al.id as "codigo do aluno", 
	al.nome as "nome do aluno", 
	count(mat.curso_id) as  "total cursos" --total_cursos
from 
	alunos as al
join 
	matriculas as mat
    	on al.id = mat.aluno_id
group by 
	al.id, al.nome
order by "total cursos" desc
limit 5;



