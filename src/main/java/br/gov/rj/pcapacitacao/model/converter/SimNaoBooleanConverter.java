package br.gov.rj.pcapacitacao.model.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class SimNaoBooleanConverter implements AttributeConverter<Boolean, String> {
	
	@Override
	public String convertToDatabaseColumn(Boolean value) {
		if (value == null) {
			return null;
		}
		return value ? "S" : "N";
	}

	@Override
	public Boolean convertToEntityAttribute(String value) {
		if (value == null) {
			return null;
		}
		return value.equals("S") ? Boolean.TRUE : Boolean.FALSE;
	}
}
