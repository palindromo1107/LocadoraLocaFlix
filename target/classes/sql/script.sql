create table filme(
	id serial primary key,
	nome varchar(50) not null,
	diretor varchar(50) not null,
	genero varchar(50) not null,
	disponivel boolean not null
);

drop table filme;