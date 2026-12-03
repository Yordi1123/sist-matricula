package com.uns.iexperimental.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import com.uns.iexperimental.model.Apoderado;
import com.uns.iexperimental.repository.ApoderadoRepository;

@Component
public class StringToApoderadoConverter implements Converter<String, Apoderado> {

    private final ApoderadoRepository apoderadoRepository;

    public StringToApoderadoConverter(ApoderadoRepository apoderadoRepository) {
        this.apoderadoRepository = apoderadoRepository;
    }

    @Override
    public Apoderado convert(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }
        return apoderadoRepository.findById(Long.valueOf(source)).orElse(null);
    }
}
