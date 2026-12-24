package com.arquitectura.java;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {
    private final String mensaje;

    public HolaController(@Value("${hola.mensaje:¡Hola desde mi IDE con Java y Gradle Fidel Toro!}") String mensaje) {
        this.mensaje = mensaje;
    }

    @GetMapping(value = "/hola", produces = "text/plain;charset=UTF-8")
    public String hola() {
        return mensaje;
    }
}
