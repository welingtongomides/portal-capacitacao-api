package br.gov.rj.pcapacitacao.model.converter;

import java.util.Optional;

import br.gov.rj.pcapacitacao.model.enums.TipoConteudoAulaEnum;
import jakarta.persistence.AttributeConverter;

public class TipoConteudoAulaEnumConverter implements AttributeConverter<TipoConteudoAulaEnum, Integer> {
    
	@Override
	public Integer convertToDatabaseColumn(TipoConteudoAulaEnum attribute) {
		if (attribute == null) {
			return null;
		}
		return attribute.getCodigo();
	}

	@Override
	public TipoConteudoAulaEnum convertToEntityAttribute(Integer dbData) {
		if (dbData == null) {
			return null;
		}

		Optional<TipoConteudoAulaEnum> byCodigo = TipoConteudoAulaEnum.findByCodigo(dbData);

		if (byCodigo.isPresent()) {
			return byCodigo.get();
		}

		return null;

	}
    
}
