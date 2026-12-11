package com.bitacorafct.bitacorafct.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.bitacorafct.bitacorafct.exception.JornadaDuplicadaException;
import com.bitacorafct.bitacorafct.service.JornadaService;

@WebMvcTest(JornadaController.class)
class JornadaControllerTest {

    private static final String REFLEXION_VALIDA =
            "Hoy he configurado el entorno de desarrollo y he revisado la documentación del proyecto.";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JornadaService jornadaService;

    @Test
    void sabadoYReflexionCortaDevuelvenFormularioConErroresEnLosDosCampos() throws Exception {
        mockMvc.perform(post("/jornadas/nueva")
                        .param("fecha", "2026-10-10")
                        .param("reflexion", "Poco"))
                .andExpect(status().isOk())
                .andExpect(view().name("jornada-nueva"))
                .andExpect(model().attributeHasFieldErrorCode("jornadaForm", "fecha", "DiaLaborable"))
                .andExpect(model().attributeHasFieldErrorCode("jornadaForm", "reflexion", "Size"));

        verify(jornadaService, never()).crearJornada(any(), anyString());
    }

    @Test
    void fechaFuturaProduceErrorEnFecha() throws Exception {
        mockMvc.perform(post("/jornadas/nueva")
                        .param("fecha", "2099-10-05")
                        .param("reflexion", REFLEXION_VALIDA))
                .andExpect(status().isOk())
                .andExpect(view().name("jornada-nueva"))
                .andExpect(model().attributeHasFieldErrorCode("jornadaForm", "fecha", "PastOrPresent"));

        verify(jornadaService, never()).crearJornada(any(), anyString());
    }

    @Test
    void datosCorrectosRedirigenYLlamanAlServicio() throws Exception {
        mockMvc.perform(post("/jornadas/nueva")
                        .param("fecha", "2026-10-05")
                        .param("reflexion", "   " + REFLEXION_VALIDA + "  "))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/jornadas"));

        verify(jornadaService).crearJornada(LocalDate.of(2026, 10, 5), REFLEXION_VALIDA);
    }

    @Test
    void jornadaDuplicadaDevuelveErrorEnFecha() throws Exception {
        LocalDate fecha = LocalDate.of(2026, 10, 5);
        when(jornadaService.crearJornada(fecha, REFLEXION_VALIDA))
                .thenThrow(new JornadaDuplicadaException(fecha));

        mockMvc.perform(post("/jornadas/nueva")
                        .param("fecha", "2026-10-05")
                        .param("reflexion", REFLEXION_VALIDA))
                .andExpect(status().isOk())
                .andExpect(view().name("jornada-nueva"))
                .andExpect(model().attributeHasFieldErrorCode("jornadaForm", "fecha", "duplicada"));
    }
}
