package com.bitacorafct.bitacorafct.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bitacorafct.bitacorafct.dto.JornadaForm;
import com.bitacorafct.bitacorafct.dto.JornadaResumenDTO;
import com.bitacorafct.bitacorafct.exception.JornadaDuplicadaException;
import com.bitacorafct.bitacorafct.service.JornadaService;

import jakarta.validation.Valid;

@Controller
public class JornadaController {

    private final JornadaService jornadaService;

    public JornadaController(JornadaService jornadaService) {
        this.jornadaService = jornadaService;
    }

    @GetMapping("/jornadas")
    public String listar(Model model) {
        List<JornadaResumenDTO> jornadas = jornadaService.listarJornadas();
        model.addAttribute("jornadas", jornadas);
        return "jornadas";
    }

    @GetMapping("/jornadas/nueva")
    public String mostrarFormulario(Model model) {
        model.addAttribute("jornadaForm", new JornadaForm());
        return "jornada-nueva";
    }

    @PostMapping("/jornadas/nueva")
    public String crear(@Valid @ModelAttribute("jornadaForm") JornadaForm form, BindingResult result) {
        if (result.hasErrors()) {
            return "jornada-nueva";
        }
        try {
            jornadaService.crearJornada(form.getFecha(), form.getReflexion().strip());
        } catch (JornadaDuplicadaException e) {
            result.rejectValue("fecha", "duplicada", e.getMessage());
            return "jornada-nueva";
        }
        return "redirect:/jornadas";
    }

    @PostMapping("/semanas/cerrar")
    public String cerrarSemana(
    		@RequestParam("fecha") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
    	jornadaService.cerrarSemana(fecha);
    	return "redirect:/jornadas";
    }

}
