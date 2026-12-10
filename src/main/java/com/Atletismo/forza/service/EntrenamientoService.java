package com.Atletismo.forza.service;

import com.Atletismo.forza.dto.EntrenamientoRequest;
import com.Atletismo.forza.dto.EntrenamientoResponse;
import com.Atletismo.forza.entity.Ejercicio;
import com.Atletismo.forza.entity.LineaEjercicio;
import com.Atletismo.forza.entity.Sesion;
import com.Atletismo.forza.entity.TipoEntrenamiento;
import com.Atletismo.forza.repository.EjercicioRepository;
import com.Atletismo.forza.repository.LineaEjercicioRepository;
import com.Atletismo.forza.repository.SesionRepository;
import com.Atletismo.forza.repository.TipoEntrenamientoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EntrenamientoService {

    private final TipoEntrenamientoRepository tipoEntrenamientoRepository;
    private final SesionRepository sesionRepository;
    private final EjercicioRepository ejercicioRepository;
    private final LineaEjercicioRepository lineaEjercicioRepository;

    public EntrenamientoService(TipoEntrenamientoRepository tipoEntrenamientoRepository,
                                SesionRepository sesionRepository,
                                EjercicioRepository ejercicioRepository,
                                LineaEjercicioRepository lineaEjercicioRepository) {
        this.tipoEntrenamientoRepository = tipoEntrenamientoRepository;
        this.sesionRepository = sesionRepository;
        this.ejercicioRepository = ejercicioRepository;
        this.lineaEjercicioRepository = lineaEjercicioRepository;
    }

    @Transactional
    public EntrenamientoResponse crear(EntrenamientoRequest request) {
        validar(request);

        TipoEntrenamiento tipo = tipoEntrenamientoRepository.save(new TipoEntrenamiento(
                request.nombre().trim(), request.notaPrevia(), request.notaFinal(),
                request.etiquetaA(), request.etiquetaB()));
        Map<String, Ejercicio> ejerciciosPorNombre = new HashMap<>();
        List<EntrenamientoResponse.SesionResponse> sesionesResponse = new ArrayList<>();

        for (EntrenamientoRequest.SesionRequest sesionRequest : request.sesiones()) {
            Sesion sesion = sesionRepository.save(new Sesion(tipo, sesionRequest.circuito()));
            List<EntrenamientoResponse.LineaEjercicioResponse> lineasResponse = new ArrayList<>();

            for (EntrenamientoRequest.EjercicioRequest ejercicioRequest : sesionRequest.ejercicios()) {
                String nombreEjercicio = ejercicioRequest.nombre().trim();
                Ejercicio ejercicio = ejerciciosPorNombre.computeIfAbsent(nombreEjercicio, nombre ->
                        ejercicioRepository.findByNombre(nombre)
                                .orElseGet(() -> ejercicioRepository.save(new Ejercicio(nombre))));
                LineaEjercicio linea = lineaEjercicioRepository.save(new LineaEjercicio(
                        sesion, ejercicio, ejercicioRequest.orden(), ejercicioRequest.rol(),
                        ejercicioRequest.prescripcion()));
                lineasResponse.add(new EntrenamientoResponse.LineaEjercicioResponse(
                        linea.getId(), ejercicio.getNombre(), linea.getOrden(), linea.getRol(),
                        linea.getPrescripcion()));
            }

            sesionesResponse.add(new EntrenamientoResponse.SesionResponse(
                    sesion.getId(), sesion.getCircuito(), lineasResponse));
        }

        return new EntrenamientoResponse(tipo.getId(), tipo.getNombre(), tipo.getNotaPrevia(),
                tipo.getNotaFinal(), tipo.getEtiquetaA(), tipo.getEtiquetaB(), sesionesResponse);
    }

    private void validar(EntrenamientoRequest request) {
        if (request == null || request.nombre() == null || request.nombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El nombre del entrenamiento es obligatorio");
        }
        if (request.sesiones() == null || request.sesiones().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El entrenamiento debe incluir al menos una sesión");
        }

        for (EntrenamientoRequest.SesionRequest sesion : request.sesiones()) {
            if (sesion == null || sesion.circuito() == null || sesion.circuito() < 1
                    || sesion.ejercicios() == null || sesion.ejercicios().isEmpty()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Cada sesión debe incluir un circuito y al menos un ejercicio");
            }
            for (EntrenamientoRequest.EjercicioRequest ejercicio : sesion.ejercicios()) {
                if (ejercicio == null || ejercicio.nombre() == null || ejercicio.nombre().isBlank()
                        || ejercicio.orden() == null || ejercicio.orden() < 1) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                            "Cada ejercicio debe incluir un nombre y un orden positivo");
                }
            }
        }
    }
}