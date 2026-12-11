package com.bitacorafct.bitacorafct.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.bitacorafct.bitacorafct.validation.DiaLaborable;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

public class JornadaForm {

    @NotNull(message = "La fecha es obligatoria.")
    @PastOrPresent(message = "No puedes registrar jornadas futuras.")
    @DiaLaborable
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fecha;

    @NotBlank(message = "La reflexión es obligatoria.")
    @Size(min = 50, max = 2000, message = "La reflexión debe tener entre 50 y 2000 caracteres.")
    private String reflexion;

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getReflexion() {
        return reflexion;
    }

    public void setReflexion(String reflexion) {
        this.reflexion = reflexion;
    }
}
