package br.gov.rj.pcapacitacao.model.converter;

import br.gov.rj.pcapacitacao.model.enums.TipoInscricaoCursoEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Optional;

@Converter
public class TipoInscricaoCursoEnumConverter implements AttributeConverter<TipoInscricaoCursoEnum, Integer> {

    @Override
    public Integer convertToDatabaseColumn(TipoInscricaoCursoEnum attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getCodigo();
    }

    @Override
    public TipoInscricaoCursoEnum convertToEntityAttribute(Integer dbData) {
        if (dbData == null) {
            return null;
        }

        Optional<TipoInscricaoCursoEnum> byCodigo = TipoInscricaoCursoEnum.findByCodigo(dbData);

        if (byCodigo.isPresent()) {
            return byCodigo.get();
        }

        return null;

    }

}
