package com.uns.iexperimental.service;

import java.util.List;

import com.uns.iexperimental.model.Apoderado;

public interface ApoderadoService {

    List<Apoderado> listar();

    Apoderado buscarPorId(Long id);

    Apoderado guardar(Apoderado apoderado);

    void eliminar(Long id);
}
