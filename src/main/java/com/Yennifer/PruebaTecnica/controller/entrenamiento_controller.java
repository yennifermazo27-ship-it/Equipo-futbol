package com.Yennifer.PruebaTecnica.controller;

import com.Yennifer.PruebaTecnica.dto.entrenamiento_request;
import com.Yennifer.PruebaTecnica.dto.jugador_response;
import com.Yennifer.PruebaTecnica.dto.mensaje_response;
import com.Yennifer.PruebaTecnica.entity.entrenamiento;
import com.Yennifer.PruebaTecnica.service.entrenamiento_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entrenamientos")
public class entrenamiento_controller {

    @Autowired
    private entrenamiento_service entrenamientoService;

    @PostMapping
    public entrenamiento guardar(
            @RequestBody entrenamiento_request request){

        return entrenamientoService
                .guardarEntrenamiento(request);
    }

    @GetMapping("/titulares")
    public Object titulares(){

        try {

            List<jugador_response> titulares =
                    entrenamientoService
                            .obtenerTitulares();

            return titulares;

        } catch (RuntimeException e){

            mensaje_response mensaje =
                    new mensaje_response();

            mensaje.setMensaje(
                    "no hay suficiente informacion para generar el equipo titular");

            return mensaje;
        }
    }
}