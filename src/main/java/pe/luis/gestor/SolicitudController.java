package pe.luis.gestor;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudController {

    record NuevaSolicitud(String titulo, String descripcion) {
    }

    record CambioEstado(String estado) {
    }

    private static final List<String> ESTADOS =
            List.of("NUEVA", "EN_PROCESO", "OBSERVADA", "CERRADA");

    private final SolicitudRepository repositorio;
    private final Clasificador clasificador;

    public SolicitudController(SolicitudRepository repositorio, Clasificador clasificador) {
        this.repositorio = repositorio;
        this.clasificador = clasificador;
    }

    @GetMapping
    public List<Solicitud> listar() {
        return repositorio.findAll();
    }

    @GetMapping("/pendientes")
    public int contarPendientes() {
        int total = 0;
        for (Solicitud solicitud : repositorio.findAll()) {
            if (!"CERRADA".equals(solicitud.getEstado())) {
                total++;
            }
        }
        return total;
    }

    @PostMapping
    public Solicitud registrar(@RequestBody NuevaSolicitud datos) {
        validar(datos.titulo(), 100, "título");
        validar(datos.descripcion(), 255, "descripción");
        Solicitud nueva = new Solicitud(datos.titulo(), datos.descripcion());
        Clasificador.Resultado r = clasificador.clasificar(datos.titulo(), datos.descripcion());
        nueva.clasificar(r.categoria(), r.prioridad());
        return repositorio.save(nueva);
    }

    private void validar(String texto, int maximo, String campo) {
        if (texto == null || texto.isBlank() || texto.length() > maximo) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Revisa el campo " + campo);
        }
    }

    @PatchMapping("/{id}/estado")
    public Solicitud cambiarEstado(@PathVariable Long id, @RequestBody CambioEstado datos) {
        if (datos.estado() == null || !ESTADOS.contains(datos.estado())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Estado no válido");
        }
        Solicitud solicitud = repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe"));
        solicitud.cambiarEstado(datos.estado());
        return repositorio.save(solicitud);
    }
}