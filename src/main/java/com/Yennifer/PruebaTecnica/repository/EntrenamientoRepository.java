package com.Yennifer.PruebaTecnica.repository;

import com.Yennifer.PruebaTecnica.entity.Entrenamiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EntrenamientoRepository extends JpaRepository<Entrenamiento, Long> {

    List<Entrenamiento> findByJugadorId(Long jugadorId);
}
