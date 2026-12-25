package pe.luis.gestor;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudController {

    record NuevaSolicitud(String titulo, String descripcion) {
    }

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
}