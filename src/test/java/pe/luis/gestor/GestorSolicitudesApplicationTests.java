package pe.luis.gestor;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// Usa una base temporal para no tocar tus datos
@SpringBootTest(properties = {"spring.datasource.url=jdbc:h2:mem:pruebas", "GEMINI_API_KEY="})
@AutoConfigureMockMvc
class GestorSolicitudesApplicationTests {

    @Autowired
    private MockMvc mvc;

    @Test
    void registraUnaSolicitud() throws Exception {
        mvc.perform(post("/api/solicitudes").contentType(MediaType.APPLICATION_JSON)
                .content("{\"titulo\":\"Impresora\",\"descripcion\":\"No imprime\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("NUEVA"));
    }

    @Test
    void rechazaTituloVacio() throws Exception {
        mvc.perform(post("/api/solicitudes").contentType(MediaType.APPLICATION_JSON)
                .content("{\"titulo\":\"\",\"descripcion\":\"Prueba\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void avisaSiLaSolicitudNoExiste() throws Exception {
        mvc.perform(patch("/api/solicitudes/999/estado").contentType(MediaType.APPLICATION_JSON)
                .content("{\"estado\":\"CERRADA\"}"))
                .andExpect(status().isNotFound());
    }
}