package com.Yennifer.PruebaTecnica.service;

import com.Yennifer.PruebaTecnica.dto.entrenamiento_request;
import com.Yennifer.PruebaTecnica.dto.jugador_response;
import com.Yennifer.PruebaTecnica.entity.entrenamiento;
import com.Yennifer.PruebaTecnica.entity.jugador;
import com.Yennifer.PruebaTecnica.repository.entrenamiento_repository;
import com.Yennifer.PruebaTecnica.repository.jugador_repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class entrenamiento_service {

    @Autowired
    private entrenamiento_repository entrenamientoRepository;

    @Autowired
    private jugador_repository jugadorRepository;

    public entrenamiento guardarEntrenamiento(
            entrenamiento_request request) {

        jugador jugador = jugadorRepository
                .findById(request.getJugadorId())
                .orElseThrow(() -> new RuntimeException("jugador no encontrado"));

        double resultado = (request.getPotenciaTiro() * 0.2) +
                (request.getVelocidad() * 0.3) +
                (request.getPases() * 0.5);

        entrenamiento entrenamiento = new entrenamiento();

        entrenamiento.setSemana(request.getSemana());
        entrenamiento.setNumeroEntrenamiento(
                request.getNumeroEntrenamiento());
        entrenamiento.setPotenciaTiro(
                request.getPotenciaTiro());
        entrenamiento.setVelocidad(
                request.getVelocidad());
        entrenamiento.setPases(
                request.getPases());
        entrenamiento.setResultado(resultado);
        entrenamiento.setJugador(jugador);

        return entrenamientoRepository.save(entrenamiento);
    }

    public List<jugador_response> obtenerTitulares() {

        List<entrenamiento> entrenamientos = entrenamientoRepository.findAll();

        Set<Integer> sesiones = new HashSet<>();

        for (entrenamiento e : entrenamientos) {
            sesiones.add(e.getNumeroEntrenamiento());
        }

        if (sesiones.size() < 3) {
            throw new RuntimeException(
                    "no hay suficiente informacion");
        }

        List<jugador_response> titulares = new ArrayList<>();

        List<jugador> jugadores = jugadorRepository.findAll();

        for (jugador j : jugadores) {

            List<entrenamiento> lista = entrenamientoRepository.findByJugadorId(j.getId());

            if (lista.isEmpty()) {
                continue;
            }

            double suma = 0;

            for (entrenamiento e : lista) {
                suma += e.getResultado();
            }

            double promedio = suma / lista.size();

            jugador_response response = new jugador_response();

            response.setNombre(j.getNombre());
            response.setPuntaje(promedio);

            titulares.add(response);
        }

        titulares.sort(
                (a, b) -> Double.compare(
                        b.getPuntaje(),
                        a.getPuntaje()));

        return titulares.stream()
                .limit(5)
                .toList();
    }
}