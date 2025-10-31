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
public enum EsferaEnum implements  BaseEnum,  Serializable {

	FEDERAL(1, "Federal"), 
	ESTADUAL(2, "Estadual"),
	MUNICIPAL(3, "Municipal"),
	DISTRITAL(4, "Distrital");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static EsferaEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<EsferaEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static EsferaEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<EsferaEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	public static Optional<EsferaEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<EsferaEnum> stream() {
		return Stream.of(EsferaEnum.values());
	}

	private EsferaEnum(Integer codigo, String descricao) {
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
