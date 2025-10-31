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
public enum GeneroEnum implements  BaseEnum,  Serializable {

	MASCULINO(1, "Masculino"), 
	FEMININO(2, "Feminino"),
	TRANSGENERO(3, "Transgênero"),
	NAO_BINARIO(4, "Não binário"),
	OUTRO(4, "Outro");

	
	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static GeneroEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<GeneroEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static GeneroEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<GeneroEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	public static Optional<GeneroEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<GeneroEnum> stream() {
		return Stream.of(GeneroEnum.values());
	}

	private GeneroEnum(Integer codigo, String descricao) {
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
