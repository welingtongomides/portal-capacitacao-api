package br.gov.rj.pcapacitacao.model.converter;

import java.util.Optional;

import br.gov.rj.pcapacitacao.model.enums.TipoVinculoEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class TipoVinculoEnumConverter implements AttributeConverter<TipoVinculoEnum, Integer> {

	@Override
	public Integer convertToDatabaseColumn(TipoVinculoEnum attribute) {
		if (attribute == null) {
			return null;
		}
		return attribute.getCodigo();
	}

	@Override
	public TipoVinculoEnum convertToEntityAttribute(Integer dbData) {
		if (dbData == null) {
			return null;
		}

		Optional<TipoVinculoEnum> byCodigo = TipoVinculoEnum.findByCodigo(dbData);

		if (byCodigo.isPresent()) {
			return byCodigo.get();
		}

		return null;

	}

}
