package br.gov.rj.pcapacitacao.model.converter;

import java.util.Optional;

import br.gov.rj.pcapacitacao.model.enums.PaisEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class PaisEnumConverter implements AttributeConverter<PaisEnum, String> {

	@Override
	public String convertToDatabaseColumn(PaisEnum attribute) {
		if (attribute == null) {
			return null;
		}
		return attribute.getCodigo();
	}

	@Override
	public PaisEnum convertToEntityAttribute(String dbData) {
		if (dbData == null) {
			return null;
		}

		Optional<PaisEnum> byCodigo = PaisEnum.findByCodigo(dbData);

		if (byCodigo.isPresent()) {
			return byCodigo.get();
		}

		return null;

	}

}
