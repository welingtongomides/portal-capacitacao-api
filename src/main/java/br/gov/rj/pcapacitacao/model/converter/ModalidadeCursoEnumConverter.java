package br.gov.rj.pcapacitacao.model.converter;

import br.gov.rj.pcapacitacao.model.enums.ModalidadeCursoEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Optional;

@Converter
public class ModalidadeCursoEnumConverter implements AttributeConverter<ModalidadeCursoEnum, Integer> {

    @Override
    public Integer convertToDatabaseColumn(ModalidadeCursoEnum attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getCodigo();
    }

    @Override
    public ModalidadeCursoEnum convertToEntityAttribute(Integer dbData) {
        if (dbData == null) {
            return null;
        }

        Optional<ModalidadeCursoEnum> byCodigo = ModalidadeCursoEnum.findByCodigo(dbData);

        if (byCodigo.isPresent()) {
            return byCodigo.get();
        }

        return null;

    }

}
