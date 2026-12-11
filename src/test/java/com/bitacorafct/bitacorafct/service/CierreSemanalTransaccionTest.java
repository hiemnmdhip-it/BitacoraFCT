package com.bitacorafct.bitacorafct.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;
import org.springframework.test.annotation.DirtiesContext;

import com.bitacorafct.bitacorafct.domain.Jornada;
import com.bitacorafct.bitacorafct.dto.CierreDTO;
import com.bitacorafct.bitacorafct.exception.JornadaSinReflexionException;
import com.bitacorafct.bitacorafct.repository.CierreSemanalRepository;
import com.bitacorafct.bitacorafct.repository.JornadaRepository;
@Profile("dev")
@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class CierreSemanalTransaccionTest {

    @Autowired
    private JornadaService jornadaService;

    @Autowired
    private JornadaRepository jornadaRepository;

    @Autowired
    private CierreSemanalRepository cierreSemanalRepository;

    @Test
    void cerrarSemana_conJornadaSinReflexion_hacerRollbackYNoCierraNada() {
        long cierresAntes = cierreSemanalRepository.count();

        assertThrows(JornadaSinReflexionException.class,
                () -> jornadaService.cerrarSemana(LocalDate.of(2026, 10, 14)));

        
        assertEquals(cierresAntes, cierreSemanalRepository.count());  

        List<Jornada> jornadas = jornadaRepository.findByFechaBetweenOrderByFechaAsc(
                LocalDate.of(2026, 10, 12), LocalDate.of(2026, 10, 18));
        assertFalse(jornadas.isEmpty());
        assertTrue(jornadas.stream().noneMatch(Jornada::estaCerrada)); 
    }

    @Test
    void cerrarSemana_semanaCompleta_cierraTodasLasJornadas() {
        CierreDTO dto = jornadaService.cerrarSemana(LocalDate.of(2026, 10, 7));

        assertEquals(LocalDate.of(2026, 10, 5), dto.lunes());         
        assertEquals(32.0, dto.totalHoras(), 0.0001);                  
        assertEquals(5, dto.numJornadas());                            

        List<Jornada> jornadas = jornadaRepository.findByFechaBetweenOrderByFechaAsc(
                LocalDate.of(2026, 10, 5), LocalDate.of(2026, 10, 11));
        assertEquals(5, jornadas.size());
        assertTrue(jornadas.stream().allMatch(Jornada::estaCerrada));   
    }
}
