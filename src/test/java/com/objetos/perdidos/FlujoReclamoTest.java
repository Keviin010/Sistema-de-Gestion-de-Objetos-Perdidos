package com.objetos.perdidos;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class FlujoReclamoTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void entregaElObjetoYRechazaLosDemasReclamos() throws Exception {
        int ana = crear("/api/personas", """
                {"nombre":"Ana","telefono":"3001","email":"ana@campus.edu","tipo":"RECLAMA"}""");
        int luis = crear("/api/personas", """
                {"nombre":"Luis","telefono":"3002","email":"luis@campus.edu","tipo":"RECLAMA"}""");
        int objeto = crear("/api/objetos", """
                {"descripcion":"Calculadora","categoriaId":1,"ubicacionId":1,"fechaEncontrado":"2026-01-15"}""");
        String reclamoAna = "{\"objetoId\":%d,\"personaId\":%d}".formatted(objeto, ana);
        String reclamoLuis = "{\"objetoId\":%d,\"personaId\":%d}".formatted(objeto, luis);

        // Sin estar en custodia todavía no se puede reclamar
        mvc.perform(post("/api/reclamos").contentType(MediaType.APPLICATION_JSON).content(reclamoAna))
                .andExpect(status().isConflict());

        mvc.perform(patch("/api/objetos/{id}/custodia", objeto)).andExpect(status().isOk());
        int primero = crear("/api/reclamos", reclamoAna);
        int segundo = crear("/api/reclamos", reclamoLuis);

        mvc.perform(patch("/api/reclamos/{id}/verificar", primero))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("VERIFICADO"));
        mvc.perform(get("/api/objetos/{id}", objeto))
                .andExpect(jsonPath("$.estado").value("RECLAMADO"));
        mvc.perform(get("/api/reclamos").param("estado", "RECHAZADO"))
                .andExpect(jsonPath("$[0].id").value(segundo));
        mvc.perform(delete("/api/personas/{id}", ana)).andExpect(status().isConflict());
    }

    @Test
    void filtraPorCategoria() throws Exception {
        int objeto = crear("/api/objetos", """
                {"descripcion":"Chaqueta","categoriaId":3,"ubicacionId":2,"fechaEncontrado":"2026-02-01"}""");

        mvc.perform(get("/api/objetos").param("categoriaId", "3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(objeto));
    }

    @Test
    void rechazaDatosIncompletos() throws Exception {
        mvc.perform(post("/api/objetos").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
    }

    private int crear(String ruta, String json) throws Exception {
        String respuesta = mvc.perform(post(ruta).contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(respuesta, "$.id");
    }
}
