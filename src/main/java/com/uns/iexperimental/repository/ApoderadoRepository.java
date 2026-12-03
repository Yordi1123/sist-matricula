package com.uns.iexperimental.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uns.iexperimental.model.Apoderado;

public interface ApoderadoRepository extends JpaRepository<Apoderado, Long> {

    Optional<Apoderado> findByDni(String dni);
}
