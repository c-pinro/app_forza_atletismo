package com.Atletismo.forza;

import com.Atletismo.forza.entity.Sesion;
import com.Atletismo.forza.entity.TipoEntrenamiento;
import com.Atletismo.forza.repository.SesionRepository;
import com.Atletismo.forza.repository.TipoEntrenamientoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:sesiones;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureMockMvc
@WithMockUser
class SesionControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private SesionRepository sesionRepository;

    @Autowired
    private TipoEntrenamientoRepository tipoEntrenamientoRepository;

    @BeforeEach
    void limpiarDatos() {
        sesionRepository.deleteAll();
        tipoEntrenamientoRepository.deleteAll();
    }

    @Test
    void obtieneTodasLasSesiones() throws Exception {
        Sesion sesion = crearSesion(2);

        mockMvc.perform(get("/api/sesiones").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(sesion.getId()))
                .andExpect(jsonPath("$[0].circuito").value(2));
    }

    @Test
    void obtieneUnaSesionPorId() throws Exception {
        Sesion sesion = crearSesion(4);

        mockMvc.perform(get("/api/sesiones/{id}", sesion.getId())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(sesion.getId()))
                .andExpect(jsonPath("$.circuito").value(4));
    }

    @Test
    void devuelve404CuandoNoExisteLaSesion() throws Exception {
        mockMvc.perform(get("/api/sesiones/{id}", Long.MAX_VALUE))
                .andExpect(status().isNotFound());
    }

    private Sesion crearSesion(Integer circuito) {
        TipoEntrenamiento tipo = tipoEntrenamientoRepository.save(
                new TipoEntrenamiento("Fuerza", null, null, null, null));
        return sesionRepository.save(new Sesion(tipo, circuito));
    }
}