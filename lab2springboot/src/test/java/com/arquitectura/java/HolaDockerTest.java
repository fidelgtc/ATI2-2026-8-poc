package com.arquitectura.java;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = HolaController.class, properties = "hola.mensaje=¡Hola mundo, ahora desde Docker Fidel Toro!")
class HolaDockerTest {
    @Autowired
    private MockMvc mvc;

    @Test
    void devuelveSaludo() throws Exception {
        mvc.perform(get("/hola"))
            .andExpect(status().isOk())
            .andExpect(content().string("¡Hola mundo, ahora desde Docker Fidel Toro!"));
    }
}
