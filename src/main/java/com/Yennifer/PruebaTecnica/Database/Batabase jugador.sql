create database prueba_tecnica;

use prueba_tecnica;

create table jugador(
    id bigint primary key auto_increment,
    nombre varchar(100) not null
);

create table entrenamiento(
    id bigint primary key auto_increment,
    semana int not null,
    numero_entrenamiento int not null,
    potencia_tiro double not null,
    velocidad double not null,
    pases int not null,
    resultado double not null,
    jugador_id bigint not null,

    foreign key (jugador_id)
    references jugador(id)
);

insert into jugador(nombre) values ('jugador1');
insert into jugador(nombre) values ('jugador2');
insert into jugador(nombre) values ('jugador3');
insert into jugador(nombre) values ('jugador4');
insert into jugador(nombre) values ('jugador5');
insert into jugador(nombre) values ('jugador6');
insert into jugador(nombre) values ('jugador7');


select*from jugador;