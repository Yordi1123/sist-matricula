package com.uns.iexperimental.controller;

import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uns.iexperimental.model.EstadoMatricula;
import com.uns.iexperimental.model.Estudiante;
import com.uns.iexperimental.model.Matricula;
import com.uns.iexperimental.service.ApoderadoService;
import com.uns.iexperimental.service.EstudianteService;
import com.uns.iexperimental.service.MatriculaService;

@Controller
@RequestMapping("/admin")
public class DashboardController {

    private final ApoderadoService apoderadoService;
    private final EstudianteService estudianteService;
    private final MatriculaService matriculaService;

    public DashboardController(
            ApoderadoService apoderadoService,
            EstudianteService estudianteService,
            MatriculaService matriculaService) {
        this.apoderadoService = apoderadoService;
        this.estudianteService = estudianteService;
        this.matriculaService = matriculaService;
    }

    @GetMapping({"", "/"})
    public String dashboard(Model model) {
        var apoderados = apoderadoService.listar();
        List<Estudiante> estudiantes = estudianteService.listar();
        List<Matricula> matriculas = matriculaService.listar();

        long estudiantesInicial = estudiantes.stream()
                .filter(e -> e.getNivel() != null && e.getNivel().equalsIgnoreCase("Inicial"))
                .count();
        long estudiantesPrimaria = estudiantes.stream()
                .filter(e -> e.getNivel() != null && e.getNivel().equalsIgnoreCase("Primaria"))
                .count();
        long estudiantesSecundaria = estudiantes.stream()
                .filter(e -> e.getNivel() != null && e.getNivel().equalsIgnoreCase("Secundaria"))
                .count();

        double recaudacionTotal = matriculas.stream()
                .filter(m -> m.getEstado() != EstadoMatricula.ANULADO && m.getMontoPagado() != null)
                .mapToDouble(Matricula::getMontoPagado)
                .sum();

        Map<EstadoMatricula, Long> conteoEstados = new EnumMap<>(EstadoMatricula.class);
        Map<EstadoMatricula, Integer> porcentajeEstados = new EnumMap<>(EstadoMatricula.class);
        int totalMat = matriculas.size();
        for (EstadoMatricula estado : EstadoMatricula.values()) {
            long count = matriculas.stream().filter(m -> m.getEstado() == estado).count();
            conteoEstados.put(estado, count);
            porcentajeEstados.put(estado, totalMat > 0 ? (int) Math.round((count * 100.0) / totalMat) : 0);
        }

        List<Matricula> matriculasRecientes = matriculas.stream()
                .sorted(Comparator.comparing(Matricula::getFechaMatricula, Comparator.nullsLast(Comparator.reverseOrder()))
                        .thenComparing(Matricula::getId, Comparator.nullsLast(Comparator.reverseOrder())))
                .limit(6)
                .toList();

        model.addAttribute("totalApoderados", apoderados.size());
        model.addAttribute("totalEstudiantes", estudiantes.size());
        model.addAttribute("estudiantesInicial", estudiantesInicial);
        model.addAttribute("estudiantesPrimaria", estudiantesPrimaria);
        model.addAttribute("estudiantesSecundaria", estudiantesSecundaria);
        model.addAttribute("totalMatriculas", totalMat);
        model.addAttribute("recaudacionTotal", recaudacionTotal);
        model.addAttribute("conteoEstados", conteoEstados);
        model.addAttribute("porcentajeEstados", porcentajeEstados);
        model.addAttribute("matriculasRecientes", matriculasRecientes);

        return "admin/dashboard";
    }
}
