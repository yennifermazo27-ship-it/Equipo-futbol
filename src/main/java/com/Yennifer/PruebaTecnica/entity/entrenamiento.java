package com.Yennifer.PruebaTecnica.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class entrenamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer semana;

    private Integer numeroEntrenamiento;

    private Double potenciaTiro;

    private Double velocidad;

    private Integer pases;

    private Double resultado;

    @ManyToOne
    @JoinColumn(name = "jugador_id")
    private jugador jugador;
}
