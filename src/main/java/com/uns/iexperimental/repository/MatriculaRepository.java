package com.uns.iexperimental.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uns.iexperimental.model.EstadoMatricula;
import com.uns.iexperimental.model.Matricula;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    List<Matricula> findByEstudianteId(Long estudianteId);

    List<Matricula> findByEstado(EstadoMatricula estado);

    List<Matricula> findByAnioLectivo(Integer anioLectivo);
}
