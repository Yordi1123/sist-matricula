package com.uns.iexperimental.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uns.iexperimental.model.EstadoMatricula;
import com.uns.iexperimental.model.Matricula;
import com.uns.iexperimental.service.EstudianteService;
import com.uns.iexperimental.service.MatriculaService;

@Controller
@RequestMapping("/matriculas")
public class MatriculaController {

    private final MatriculaService matriculaService;
    private final EstudianteService estudianteService;

    public MatriculaController(MatriculaService matriculaService, EstudianteService estudianteService) {
        this.matriculaService = matriculaService;
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("matriculas", matriculaService.listar());
        return "matriculas/list";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("matricula", new Matricula());
        model.addAttribute("estudiantes", estudianteService.listar());
        return "matriculas/form";
    }

    @PostMapping("/registrar")
    public String registrar(@ModelAttribute Matricula matricula) {
        matriculaService.registrarMatricula(matricula);
        return "redirect:/matriculas";
    }

    @GetMapping("/estado/{id}/{estado}")
    public String actualizarEstado(@PathVariable Long id, @PathVariable EstadoMatricula estado) {
        matriculaService.actualizarEstado(id, estado);
        return "redirect:/matriculas";
    }
}
