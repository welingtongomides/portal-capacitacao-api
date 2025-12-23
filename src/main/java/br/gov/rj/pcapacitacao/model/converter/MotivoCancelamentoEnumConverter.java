package br.gov.rj.pcapacitacao.model.converter;

import java.util.Optional;

import br.gov.rj.pcapacitacao.model.enums.MotivoCancelamentoEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class MotivoCancelamentoEnumConverter implements AttributeConverter<MotivoCancelamentoEnum, Integer> {

    @Override
    public Integer convertToDatabaseColumn(MotivoCancelamentoEnum attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getCodigo();
    }

    @Override
    public MotivoCancelamentoEnum convertToEntityAttribute(Integer dbData) {
        if (dbData == null) {
            return null;
        }

        Optional<MotivoCancelamentoEnum> byCodigo = MotivoCancelamentoEnum.findByCodigo(dbData);

        if (byCodigo.isPresent()) {
            return byCodigo.get();
        }

        return null;

    }

}
