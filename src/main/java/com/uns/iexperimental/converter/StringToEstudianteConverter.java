package com.uns.iexperimental.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import com.uns.iexperimental.model.Estudiante;
import com.uns.iexperimental.repository.EstudianteRepository;

@Component
public class StringToEstudianteConverter implements Converter<String, Estudiante> {

    private final EstudianteRepository estudianteRepository;

    public StringToEstudianteConverter(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    @Override
    public Estudiante convert(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }
        return estudianteRepository.findById(Long.valueOf(source)).orElse(null);
    }
}
