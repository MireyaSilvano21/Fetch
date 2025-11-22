package com.example.Fetch;

                                                                                                                                                                                           import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class HolaController {

    @PostMapping(
            path = "/saludo",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Map<String, String> saludar(@RequestBody Map<String, String> datos) {

        String nombre = datos.get("nombre");
        String apPaterno = datos.get("apPaterno");
        String apMaterno = datos.get("apMaterno");
        String correo = datos.get("correo");

        String mensaje = "Hola " + nombre + " " + apPaterno + " " + apMaterno
                + ", tu correo es: " + correo;

        return Map.of("mensaje", mensaje);
    }
}