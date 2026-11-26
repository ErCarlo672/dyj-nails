package es.des.api;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * API REST de ejemplo. Sin @CrossOrigin ni configuración CORS:
 * la SPA y la API se sirven desde el mismo origen a través de Nginx.
 */
@RestController
@RequestMapping("/api")
public class ApiController {

    public record Libro(int id, String titulo, String autor, int anio) {}

    @GetMapping("/libros")
    public List<Libro> libros() {
        return List.of(
            new Libro(1, "Don Quijote de la Mancha", "Miguel de Cervantes", 1605),
            new Libro(2, "La Regenta", "Leopoldo Alas Clarín", 1884),
            new Libro(3, "Niebla", "Miguel de Unamuno", 1914),
            new Libro(4, "La casa de Bernarda Alba", "Federico García Lorca", 1945));
    }

    /** Muestra lo que Spring "ve" tras aplicar las cabeceras X-Forwarded-*. */
    @GetMapping("/info")
    public Map<String, Object> info(HttpServletRequest req) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("scheme", req.getScheme());
        m.put("secure", req.isSecure());
        m.put("serverName", req.getServerName());
        m.put("serverPort", req.getServerPort());
        m.put("remoteAddr", req.getRemoteAddr());
        m.put("requestURL", req.getRequestURL().toString());
        m.put("enlaceGenerado", ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/api/libros").toUriString());
        return m;
    }
}
