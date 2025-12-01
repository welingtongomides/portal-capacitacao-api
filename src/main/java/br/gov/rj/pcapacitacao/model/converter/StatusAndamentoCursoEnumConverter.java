package br.gov.rj.pcapacitacao.model.converter;

import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Optional;

@Converter
public class StatusAndamentoCursoEnumConverter implements AttributeConverter<StatusAndamentoCursoEnum, Integer> {


    @Override
    public Integer convertToDatabaseColumn(StatusAndamentoCursoEnum attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getCodigo();
    }

    @Override
    public StatusAndamentoCursoEnum convertToEntityAttribute(Integer dbData) {
        if (dbData == null) {
            return null;
        }

        Optional<StatusAndamentoCursoEnum> byCodigo = StatusAndamentoCursoEnum.findByCodigo(dbData);

        if (byCodigo.isPresent()) {
            return byCodigo.get();
        }

        return null;

    }

}
