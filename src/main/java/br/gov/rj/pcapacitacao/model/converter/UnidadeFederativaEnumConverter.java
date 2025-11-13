package br.gov.rj.pcapacitacao.model.converter;

import java.util.Optional;

import br.gov.rj.pcapacitacao.model.enums.UnidadeFederativaEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class UnidadeFederativaEnumConverter implements AttributeConverter<UnidadeFederativaEnum, String> {

	@Override
	public String convertToDatabaseColumn(UnidadeFederativaEnum attribute) {
		if (attribute == null) {
			return null;
		}
		return attribute.getSigla();
	}

	@Override
	public UnidadeFederativaEnum convertToEntityAttribute(String dbData) {
		if (dbData == null) {
			return null;
		}

		Optional<UnidadeFederativaEnum> byCodigo = UnidadeFederativaEnum.findBySigla(dbData);

		if (byCodigo.isPresent()) {
			return byCodigo.get();
		}

		return null;

	}

}
