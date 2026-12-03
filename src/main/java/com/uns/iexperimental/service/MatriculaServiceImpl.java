package com.uns.iexperimental.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.uns.iexperimental.model.EstadoMatricula;
import com.uns.iexperimental.model.Matricula;
import com.uns.iexperimental.repository.MatriculaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class MatriculaServiceImpl implements MatriculaService {

    private final MatriculaRepository matriculaRepository;

    public MatriculaServiceImpl(MatriculaRepository matriculaRepository) {
        this.matriculaRepository = matriculaRepository;
    }

    @Override
    public List<Matricula> listar() {
        return matriculaRepository.findAll();
    }

    @Override
    public Matricula buscarPorId(Long id) {
        return matriculaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Matricula no encontrada con id: " + id));
    }

    @Override
    public Matricula registrarMatricula(Matricula matricula) {
        matricula.setFechaMatricula(LocalDate.now());
        matricula.setEstado(EstadoMatricula.PENDIENTE);
        return matriculaRepository.save(matricula);
    }

    @Override
    public Matricula actualizarEstado(Long id, EstadoMatricula nuevoEstado) {
        Matricula matricula = buscarPorId(id);
        matricula.setEstado(nuevoEstado);
        return matriculaRepository.save(matricula);
    }

    @Override
    public List<Matricula> listarPorEstado(EstadoMatricula estado) {
        return matriculaRepository.findByEstado(estado);
    }
}
