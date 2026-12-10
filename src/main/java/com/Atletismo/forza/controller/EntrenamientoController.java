package com.Atletismo.forza.controller;

import com.Atletismo.forza.dto.EntrenamientoRequest;
import com.Atletismo.forza.dto.EntrenamientoResponse;
import com.Atletismo.forza.service.EntrenamientoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/entrenamientos")
public class EntrenamientoController {

    private final EntrenamientoService entrenamientoService;

    public EntrenamientoController(EntrenamientoService entrenamientoService) {
        this.entrenamientoService = entrenamientoService;
    }

    @PostMapping
    public ResponseEntity<EntrenamientoResponse> crearEntrenamiento(
            @RequestBody EntrenamientoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(entrenamientoService.crear(request));
    }
}