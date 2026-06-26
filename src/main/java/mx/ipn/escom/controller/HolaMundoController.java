package mx.ipn.escom.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HolaMundoController {

    // GET /api/saludo
    // Endpoint principal de verificacion
    @GetMapping("/saludo")
    public String saludo() {
        return "API desplegada correctamente en Render - ESCOM IPN";
    }

    // GET /api/saludo/{nombre}
    // Saludo personalizado
    @GetMapping("/saludo/{nombre}")
    public String saludoPersonalizado(@PathVariable String nombre) {
        return "Hola, " + nombre + "! API funcionando en Render.";
    }

    // GET /api/info
    // Devuelve informacion del servicio en JSON
    @GetMapping("/info")
    public Map<String, String> info() {
        Map<String, String> datos = new HashMap<>();
        datos.put("servicio", "api-simple");
        datos.put("version", "0.0.1-SNAPSHOT");
        datos.put("autor", "Carpio Becerra Erick Gustavo");
        datos.put("institucion", "ESCOM - IPN");
        datos.put("timestamp", LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        return datos;
    }

    // GET /api/estado
    // Health check simple
    @GetMapping("/estado")
    public Map<String, String> estado() {
        Map<String, String> estado = new HashMap<>();
        estado.put("estado", "UP");
        estado.put("mensaje", "El servicio esta activo y respondiendo.");
        return estado;
    }
}
