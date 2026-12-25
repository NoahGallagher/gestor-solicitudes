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

    public SolicitudController(SolicitudRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Solicitud> listar() {
        return repositorio.findAll();
    }

    @PostMapping
    public Solicitud registrar(@RequestBody NuevaSolicitud datos) {
        return repositorio.save(new Solicitud(datos.titulo(), datos.descripcion()));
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