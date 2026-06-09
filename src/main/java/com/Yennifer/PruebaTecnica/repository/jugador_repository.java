package com.Yennifer.PruebaTecnica.repository;

import com.Yennifer.PruebaTecnica.entity.jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository


   public interface jugador_repository extends JpaRepository<jugador, Long> {
    

}

