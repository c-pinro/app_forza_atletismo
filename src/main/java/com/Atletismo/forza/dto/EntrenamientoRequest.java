package com.Atletismo.forza.dto;

import java.util.List;

public record EntrenamientoRequest(String nombre, String notaPrevia, String notaFinal,
                                   String etiquetaA, String etiquetaB,
                                   List<SesionRequest> sesiones) {

    public record SesionRequest(Integer circuito, List<EjercicioRequest> ejercicios) {
    }

    public record EjercicioRequest(String nombre, Integer orden, String rol, String prescripcion) {
    }
}