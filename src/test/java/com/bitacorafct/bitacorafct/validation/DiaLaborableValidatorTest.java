package com.bitacorafct.bitacorafct.validation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class DiaLaborableValidatorTest {

    private final DiaLaborableValidator validator = new DiaLaborableValidator();

    @ParameterizedTest
    @ValueSource(strings = { "2026-10-05", "2026-10-06", "2026-10-07", "2026-10-08", "2026-10-09" })
    void aceptaDeLunesAViernes(String fecha) {
        assertTrue(validator.isValid(LocalDate.parse(fecha), null));
    }

    @ParameterizedTest
    @ValueSource(strings = { "2026-10-10", "2026-10-11" })
    void rechazaSabadoYDomingo(String fecha) {
        assertFalse(validator.isValid(LocalDate.parse(fecha), null));
    }

    @Test
    void aceptaNull() {
        assertTrue(validator.isValid(null, null));
    }
}
