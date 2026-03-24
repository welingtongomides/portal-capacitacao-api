package br.gov.rj.pcapacitacao.model.converter;

import java.util.Optional;

import br.gov.rj.pcapacitacao.model.enums.TipoConteudoModuloEnum;
import jakarta.persistence.AttributeConverter;

public class TipoConteudoModuloEnumConverter implements AttributeConverter<TipoConteudoModuloEnum, Integer> {

	@Override
	public Integer convertToDatabaseColumn(TipoConteudoModuloEnum attribute) {
		if (attribute == null) {
			return null;
		}
		return attribute.getCodigo();
	}

	@Override
	public TipoConteudoModuloEnum convertToEntityAttribute(Integer dbData) {
		if (dbData == null) {
			return null;
		}

		Optional<TipoConteudoModuloEnum> byCodigo = TipoConteudoModuloEnum.findByCodigo(dbData);

		if (byCodigo.isPresent()) {
			return byCodigo.get();
		}

		return null;

	}
}
