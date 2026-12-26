package pe.luis.gestor;

import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class Clasificador {

    record Resultado(String categoria, String prioridad) { }
    record Respuesta(List<Candidato> candidates) { }
    record Candidato(Contenido content) { }
    record Contenido(List<Parte> parts) { }
    record Parte(String text) { }

    private static final Logger LOG = LoggerFactory.getLogger(Clasificador.class);
    private static final List<String> CATEGORIAS = List.of("SOPORTE", "PAGOS", "CERTIFICADOS", "OTROS");
    private static final List<String> PRIORIDADES = List.of("ALTA", "MEDIA", "BAJA");
    private static final String URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent";

    private final String clave;
    private final RestClient cliente;

    public Clasificador(@Value("${GEMINI_API_KEY:}") String clave) {
        this.clave = clave;
        SimpleClientHttpRequestFactory fabrica = new SimpleClientHttpRequestFactory();
        fabrica.setConnectTimeout(5000);
        fabrica.setReadTimeout(15000);
        this.cliente = RestClient.builder().requestFactory(fabrica).build();
    }

    Resultado clasificar(String titulo, String descripcion) {
        Resultado sinClasificar = new Resultado("SIN_CLASIFICAR", "SIN_CLASIFICAR");
        if (clave.isBlank()) {
            return sinClasificar;
        }
        String pedido = "Clasifica esta solicitud. Responde solo CATEGORIA;PRIORIDAD. "
                + "Categorias: " + CATEGORIAS + ". Prioridades: " + PRIORIDADES + ". "
                + "Solicitud: " + titulo + ". " + descripcion;
        try {
            Respuesta respuesta = cliente.post()
                    .uri(URL)
                    .header("x-goog-api-key", clave)
                    .body(Map.of("contents", List.of(Map.of("parts", List.of(Map.of("text", pedido))))))
                    .retrieve()
                    .body(Respuesta.class);
            String[] partes = respuesta.candidates().get(0).content().parts().get(0)
                    .text().trim().toUpperCase().split(";");
            if (partes.length == 2 && CATEGORIAS.contains(partes[0].trim())
                    && PRIORIDADES.contains(partes[1].trim())) {
                return new Resultado(partes[0].trim(), partes[1].trim());
            }
        } catch (Exception error) {
            LOG.warn("No se pudo clasificar: {}", error.getMessage());
        }
        return sinClasificar;
    }
}