package br.gov.rj.pcapacitacao.model.enums;

import java.io.Serializable;
import java.util.Optional;
import java.util.stream.Stream;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import br.gov.rj.pcapacitacao.config.annotations.Dominio;

@JsonSerialize
@JsonDeserialize
@Dominio
public enum TipoArquivoEnum implements  BaseEnum,  Serializable {

	IMAGEM(1, "Imagem"), 
	VIDEO(2, "Vídeo"),
	DOCUMENTO(3, "Documento"),
	AUDIO(4, "Áudio");
	
	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static TipoArquivoEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoArquivoEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static TipoArquivoEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoArquivoEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	public static Optional<TipoArquivoEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<TipoArquivoEnum> stream() {
		return Stream.of(TipoArquivoEnum.values());
	}

	private TipoArquivoEnum(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	@JsonValue
	public Integer getCodigo() {
		return codigo;
	}

	public String getDescricao() {
		return descricao;
	}
}
