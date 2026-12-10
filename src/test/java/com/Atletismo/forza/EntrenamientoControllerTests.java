package com.Atletismo.forza;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:entrenamientos;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureMockMvc
@WithMockUser
class EntrenamientoControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @BeforeEach
    void limpiarDatos() {
        jdbcTemplate.update("delete from linea_ejercicio");
        jdbcTemplate.update("delete from sesion");
        jdbcTemplate.update("delete from semana");
        jdbcTemplate.update("delete from tipo_entrenamiento");
        jdbcTemplate.update("delete from ejercicio");
    }

    @Test
    void creaEntrenamientoConSesionesYEjerciciosDelExcel() throws Exception {
        String request = """
                {
                  "nombre": "Fortalecimiento general",
                  "notaPrevia": "Trabajo de movilidad y propiocepción",
                  "notaFinal": null,
                  "etiquetaA": "Principal",
                  "etiquetaB": "Secundario",
                  "sesiones": [
                    {
                      "circuito": 1,
                      "ejercicios": [
                        {
                          "nombre": "Sentadilla completa",
                          "orden": 1,
                          "rol": "principal",
                          "prescripcion": "3x12"
                        }
                      ]
                    }
                  ]
                }
                """;

        mockMvc.perform(post("/api/entrenamientos")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Fortalecimiento general"))
                .andExpect(jsonPath("$.sesiones[0].circuito").value(1))
                .andExpect(jsonPath("$.sesiones[0].lineasEjercicio[0].ejercicio")
                        .value("Sentadilla completa"))
                .andExpect(jsonPath("$.sesiones[0].lineasEjercicio[0].prescripcion")
                        .value("3x12"));

        assertCount("tipo_entrenamiento", 1);
        assertCount("sesion", 1);
        assertCount("ejercicio", 1);
        assertCount("linea_ejercicio", 1);
    }

    @Test
    void rechazaEntrenamientoSinSesiones() throws Exception {
        String request = """
                {
                  "nombre": "Fortalecimiento general",
                  "sesiones": []
                }
                """;

        mockMvc.perform(post("/api/entrenamientos")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest());

        assertCount("tipo_entrenamiento", 0);
    }

    private void assertCount(String table, int expected) {
        Integer actual = jdbcTemplate.queryForObject("select count(*) from " + table, Integer.class);
        org.junit.jupiter.api.Assertions.assertEquals(expected, actual);
    }
}