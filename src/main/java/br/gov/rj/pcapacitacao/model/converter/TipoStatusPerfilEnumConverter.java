package br.gov.rj.pcapacitacao.model.converter;

import java.util.Optional;

import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class TipoStatusPerfilEnumConverter implements AttributeConverter<TipoStatusPerfilEnum, Integer> {

	@Override
	public Integer convertToDatabaseColumn(TipoStatusPerfilEnum attribute) {
		if (attribute == null) {
			return null;
		}
		return attribute.getCodigo();
	}

	@Override
	public TipoStatusPerfilEnum convertToEntityAttribute(Integer dbData) {
		if (dbData == null) {
			return null;
		}

		Optional<TipoStatusPerfilEnum> byCodigo = TipoStatusPerfilEnum.findByCodigo(dbData);

		if (byCodigo.isPresent()) {
			return byCodigo.get();
		}

		return null;

	}

}
