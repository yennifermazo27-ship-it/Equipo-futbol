package com.Yennifer.PruebaTecnica.controller;

import com.Yennifer.PruebaTecnica.dto.EntrenamientoRequest;
import com.Yennifer.PruebaTecnica.dto.JugadorResponse;
import com.Yennifer.PruebaTecnica.dto.MensajeResponse;
import com.Yennifer.PruebaTecnica.entity.Entrenamiento;
import com.Yennifer.PruebaTecnica.service.EntrenamientoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entrenamientos")
public class EntrenamientoController {

    @Autowired
    private EntrenamientoService entrenamientoService;

    @PostMapping
    public Entrenamiento guardar(
            @RequestBody EntrenamientoRequest request){

        return entrenamientoService
                .guardarEntrenamiento(request);
    }

    @GetMapping("/titulares")
    public Object titulares(){

        try {

            List<JugadorResponse> titulares =
                    entrenamientoService
                            .obtenerTitulares();

            return titulares;

        } catch (RuntimeException e){

            MensajeResponse mensaje =
                    new MensajeResponse();

            mensaje.setMensaje(
                    "no hay suficiente informacion para generar el equipo titular");

            return mensaje;
        }
    }
}