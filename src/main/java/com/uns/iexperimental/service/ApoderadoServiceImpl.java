package com.uns.iexperimental.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.uns.iexperimental.model.Apoderado;
import com.uns.iexperimental.repository.ApoderadoRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ApoderadoServiceImpl implements ApoderadoService {

    private final ApoderadoRepository apoderadoRepository;

    public ApoderadoServiceImpl(ApoderadoRepository apoderadoRepository) {
        this.apoderadoRepository = apoderadoRepository;
    }

    @Override
    public List<Apoderado> listar() {
        return apoderadoRepository.findAll();
    }

    @Override
    public Apoderado buscarPorId(Long id) {
        return apoderadoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Apoderado no encontrado con id: " + id));
    }

    @Override
    public Apoderado guardar(Apoderado apoderado) {
        return apoderadoRepository.save(apoderado);
    }

    @Override
    public void eliminar(Long id) {
        Apoderado apoderado = buscarPorId(id);
        apoderadoRepository.delete(apoderado);
    }
}
