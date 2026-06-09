package com.Yennifer.PruebaTecnica.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
}
