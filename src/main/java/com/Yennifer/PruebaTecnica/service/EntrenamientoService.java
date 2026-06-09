package com.Yennifer.PruebaTecnica.service;

import com.Yennifer.PruebaTecnica.dto.EntrenamientoRequest;
import com.Yennifer.PruebaTecnica.dto.JugadorResponse;
import com.Yennifer.PruebaTecnica.entity.Entrenamiento;
import com.Yennifer.PruebaTecnica.entity.Jugador;
import com.Yennifer.PruebaTecnica.repository.EntrenamientoRepository;
import com.Yennifer.PruebaTecnica.repository.JugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EntrenamientoService {

    @Autowired
    private EntrenamientoRepository entrenamientoRepository;

    @Autowired
    private JugadorRepository JugadorRepository;

    public Entrenamiento guardarEntrenamiento(
            EntrenamientoRequest request) {

        Jugador jugador = JugadorRepository
                .findById(request.getJugadorId())
                .orElseThrow(() -> new RuntimeException("jugador no encontrado"));

        double resultado = (request.getPotenciaTiro() * 0.2) +
                (request.getVelocidad() * 0.3) +
                (request.getPases() * 0.5);

        Entrenamiento entrenamiento = new Entrenamiento();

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

    public List<JugadorResponse> obtenerTitulares() {

        List<Entrenamiento> entrenamientos = entrenamientoRepository.findAll();

        Set<Integer> sesiones = new HashSet<>();

        for (Entrenamiento e : entrenamientos) {
            sesiones.add(e.getNumeroEntrenamiento());
        }

        if (sesiones.size() < 3) {
            throw new RuntimeException(
                    "no hay suficiente informacion");
        }

        List<JugadorResponse> titulares = new ArrayList<>();

        List<Jugador> jugadores = JugadorRepository.findAll();

        for (Jugador j : jugadores) {

            List<Entrenamiento> lista = entrenamientoRepository.findByJugadorId(j.getId());

            if (lista.isEmpty()) {
                continue;
            }

            double suma = 0;

            for (Entrenamiento e : lista) {
                suma += e.getResultado();
            }

            double promedio = suma / lista.size();

            JugadorResponse response = new JugadorResponse();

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