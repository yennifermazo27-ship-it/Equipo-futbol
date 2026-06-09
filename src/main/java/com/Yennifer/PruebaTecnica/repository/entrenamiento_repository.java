package com.Yennifer.PruebaTecnica.repository;

import com.Yennifer.PruebaTecnica.entity.entrenamiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface entrenamiento_repository extends JpaRepository<entrenamiento, Long> {

    List<entrenamiento> findByJugadorId(Long jugadorId);
}
