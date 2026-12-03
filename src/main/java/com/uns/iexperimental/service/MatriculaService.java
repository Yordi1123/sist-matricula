package com.uns.iexperimental.service;

import java.util.List;

import com.uns.iexperimental.model.EstadoMatricula;
import com.uns.iexperimental.model.Matricula;

public interface MatriculaService {

    List<Matricula> listar();

    Matricula buscarPorId(Long id);

    Matricula registrarMatricula(Matricula matricula);

    Matricula actualizarEstado(Long id, EstadoMatricula nuevoEstado);

    List<Matricula> listarPorEstado(EstadoMatricula estado);
}
