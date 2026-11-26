package es.dyjnails.api;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * API de DYJ Nails. Sin @CrossOrigin ni configuración CORS:
 * la SPA y la API se sirven desde el mismo origen a través de Nginx.
 */
@RestController
@RequestMapping("/api")
public class ApiController {

    public record Servicio(int id, String nombre, double precio) {}

    @GetMapping("/servicios")
    public List<Servicio> servicios() {
        return List.of(
            new Servicio(1, "Manicura semipermanente", 20.0),
            new Servicio(2, "Uñas de gel", 35.0),
            new Servicio(3, "Nail art (por uña)", 3.0),
            new Servicio(4, "Pedicura completa", 28.0));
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
                .path("/api/servicios").toUriString());
        return m;
    }
}
