package br.gov.rj.pcapacitacao.model.converter;

import java.util.Optional;

import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class TipoArquivoEnumConverter implements AttributeConverter<TipoArquivoEnum, Integer> {

	@Override
	public Integer convertToDatabaseColumn(TipoArquivoEnum attribute) {
		if (attribute == null) {
			return null;
		}
		return attribute.getCodigo();
	}

	@Override
	public TipoArquivoEnum convertToEntityAttribute(Integer dbData) {
		if (dbData == null) {
			return null;
		}

		Optional<TipoArquivoEnum> byCodigo = TipoArquivoEnum.findByCodigo(dbData);

		if (byCodigo.isPresent()) {
			return byCodigo.get();
		}

		return null;

	}

}
