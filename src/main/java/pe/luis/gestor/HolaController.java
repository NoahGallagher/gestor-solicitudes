package pe.luis.gestor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {

    @GetMapping("/api/hola")
    public String hola() {
        return "Gestor de solicitudes funcionando";
    }
}