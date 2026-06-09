package com.Yennifer.PruebaTecnica.dto;

import lombok.Data;

@Data
public class entrenamiento_request {

    private Long jugadorId;

    private Integer semana;

    private Integer numeroEntrenamiento;

    private Double potenciaTiro;

    private Double velocidad;

    private Integer pases;
}