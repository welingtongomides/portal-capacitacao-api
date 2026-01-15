package br.gov.rj.pcapacitacao.model.converter;

import br.gov.rj.pcapacitacao.model.enums.TipoNotaAvaliacaoEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Optional;

@Converter
public class TipoNotaAvaliacaoEnumConverter implements AttributeConverter<TipoNotaAvaliacaoEnum, Integer> {


    @Override
    public Integer convertToDatabaseColumn(TipoNotaAvaliacaoEnum attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getCodigo();
    }

    @Override
    public TipoNotaAvaliacaoEnum convertToEntityAttribute(Integer dbData) {
        if (dbData == null) {
            return null;
        }

        Optional<TipoNotaAvaliacaoEnum> byCodigo = TipoNotaAvaliacaoEnum.findByCodigo(dbData);

        if (byCodigo.isPresent()) {
            return byCodigo.get();
        }

        return null;

    }

}
