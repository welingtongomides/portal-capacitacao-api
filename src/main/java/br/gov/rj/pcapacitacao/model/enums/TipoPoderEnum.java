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
public enum PoderEnum implements  BaseEnum,  Serializable {

	EXECUTIVO(1, "Executivo"), 
	LEGISLATIVO(2, "Legislativo"),
	JUDICIARIO(3, "Judiciário");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static PoderEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<PoderEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static PoderEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<PoderEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	public static Optional<PoderEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<PoderEnum> stream() {
		return Stream.of(PoderEnum.values());
	}

	private PoderEnum(Integer codigo, String descricao) {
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
