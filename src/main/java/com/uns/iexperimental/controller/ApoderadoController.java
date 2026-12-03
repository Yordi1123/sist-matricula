package com.uns.iexperimental.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.uns.iexperimental.model.Apoderado;
import com.uns.iexperimental.service.ApoderadoService;

@Controller
@RequestMapping("/apoderados")
public class ApoderadoController {

    private final ApoderadoService apoderadoService;

    public ApoderadoController(ApoderadoService apoderadoService) {
        this.apoderadoService = apoderadoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("apoderados", apoderadoService.listar());
        return "apoderados/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("apoderado", new Apoderado());
        return "apoderados/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("apoderado", apoderadoService.buscarPorId(id));
        return "apoderados/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Apoderado apoderado) {
        apoderadoService.guardar(apoderado);
        return "redirect:/apoderados";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        apoderadoService.eliminar(id);
        return "redirect:/apoderados";
    }
}
