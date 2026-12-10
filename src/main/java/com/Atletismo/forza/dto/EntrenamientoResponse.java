package com.Atletismo.forza.dto;

import java.util.List;
//record: clase inmutable (final)

public record EntrenamientoResponse(Long id, String nombre, String notaPrevia, String notaFinal,
                                    String etiquetaA, String etiquetaB,
                                    List<SesionResponse> sesiones) {

    public record SesionResponse(Long id, Integer circuito,
                                 List<LineaEjercicioResponse> lineasEjercicio) {
    }

    public record LineaEjercicioResponse(Long id, String ejercicio, Integer orden,
                                         String rol, String prescripcion) {
    }
}