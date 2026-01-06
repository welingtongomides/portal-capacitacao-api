package br.gov.rj.pcapacitacao.model.converter;

import java.util.Optional;

import br.gov.rj.pcapacitacao.model.enums.StatusInscricaoCursoEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class StatusInscricaoCursoEnumConverter implements AttributeConverter<StatusInscricaoCursoEnum, Integer> {

    @Override
    public Integer convertToDatabaseColumn(StatusInscricaoCursoEnum attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getCodigo();
    }

    @Override
    public StatusInscricaoCursoEnum convertToEntityAttribute(Integer dbData) {
        if (dbData == null) {
            return null;
        }

        Optional<StatusInscricaoCursoEnum> byCodigo = StatusInscricaoCursoEnum.findByCodigo(dbData);

        if (byCodigo.isPresent()) {
            return byCodigo.get();
        }

        return null;

    }

}
