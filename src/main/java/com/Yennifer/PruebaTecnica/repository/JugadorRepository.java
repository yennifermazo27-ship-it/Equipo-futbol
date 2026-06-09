package com.Yennifer.PruebaTecnica.repository;

import com.Yennifer.PruebaTecnica.entity.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository


   public interface JugadorRepository extends JpaRepository<Jugador, Long> {
    

}

