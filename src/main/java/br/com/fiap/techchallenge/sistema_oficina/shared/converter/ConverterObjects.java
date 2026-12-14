package br.com.fiap.techchallenge.sistema_oficina.shared.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ConverterObjects {

    private static final Logger log = LoggerFactory.getLogger(ConverterObjects.class);

    private final ObjectMapper objectMapper;

    public ConverterObjects(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public <S, T> List<T> converterListOfObjectsToListOfObjects(List<S> source, Class<T> outPutClass) {
        if (source == null || source.isEmpty()) {
            throw new RuntimeException("The list cannot be empty");
        }

        return source.stream()
                .map(entity -> converterObjectToObject(entity, outPutClass))
                .collect(Collectors.toList());
    }

    public <S, T> T converterObjectToObject(S source, Class<T> outPutClass) {
        if (source == null) {
            throw new RuntimeException("Source cannot be null");
        }

        try {
            
            String json = objectMapper.writeValueAsString(source);
            return objectMapper.readValue(json, outPutClass);

        } catch (JsonProcessingException e) {
            log.error("Error converting object: {}", e.getMessage(), e);
            throw new RuntimeException("Error converting object", e);
        }
    }

}
