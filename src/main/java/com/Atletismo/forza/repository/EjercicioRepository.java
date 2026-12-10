package com.Atletismo.forza.repository;

import com.Atletismo.forza.entity.Ejercicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EjercicioRepository extends JpaRepository<Ejercicio, Long> {

    Optional<Ejercicio> findByNombre(String nombre);
}