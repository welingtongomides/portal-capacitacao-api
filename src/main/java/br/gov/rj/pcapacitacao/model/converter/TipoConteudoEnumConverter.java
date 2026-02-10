package br.gov.rj.pcapacitacao.model.converter;

import java.util.Optional;

import br.gov.rj.pcapacitacao.model.enums.TipoConteudoEnum;
import jakarta.persistence.AttributeConverter;

public class TipoConteudoEnumConverter implements AttributeConverter<TipoConteudoEnum, Integer> {

	@Override
	public Integer convertToDatabaseColumn(TipoConteudoEnum attribute) {
		if (attribute == null) {
			return null;
		}
		return attribute.getCodigo();
	}

	@Override
	public TipoConteudoEnum convertToEntityAttribute(Integer dbData) {
		if (dbData == null) {
			return null;
		}

		Optional<TipoConteudoEnum> byCodigo = TipoConteudoEnum.findByCodigo(dbData);

		if (byCodigo.isPresent()) {
			return byCodigo.get();
		}

		return null;

	}
}
