package com.uns.iexperimental.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.uns.iexperimental.model.Estudiante;
import com.uns.iexperimental.repository.EstudianteRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteServiceImpl(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    @Override
    public List<Estudiante> listar() {
        return estudianteRepository.findAll();
    }

    @Override
    public Estudiante buscarPorId(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Estudiante no encontrado con id: " + id));
    }

    @Override
    public Estudiante guardar(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    @Override
    public void eliminar(Long id) {
        Estudiante estudiante = buscarPorId(id);
        estudianteRepository.delete(estudiante);
    }

    @Override
    public List<Estudiante> listarPorApoderado(Long apoderadoId) {
        return estudianteRepository.findByApoderadoId(apoderadoId);
    }
}
