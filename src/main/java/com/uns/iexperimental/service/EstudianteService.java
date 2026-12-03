package com.uns.iexperimental.service;

import java.util.List;

import com.uns.iexperimental.model.Estudiante;

public interface EstudianteService {

    List<Estudiante> listar();

    Estudiante buscarPorId(Long id);

    Estudiante guardar(Estudiante estudiante);

    void eliminar(Long id);

    List<Estudiante> listarPorApoderado(Long apoderadoId);
}
