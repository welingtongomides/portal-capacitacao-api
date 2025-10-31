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
public enum NivelEscolaridadeEnum implements  BaseEnum,  Serializable {

	ELEMENTAR(1, "Elementar"), 
	FUNDAMENTAL(2, "Fundamental"),
	MEDIO(3, "Médio"),
	MEDIO_TECNICO(4, "Médio Técnico"),
	SUPERIOR(4, "Superior"),
	POS_GRADUACAO(4, "Pós-graduação"),
	MESTRADO(4, "Mestrado"),
	DOUTORADO(4, "Doutorado"),
	POS_DOUTORADO(4, "Pós-doutorado");

	
	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static NivelEscolaridadeEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<NivelEscolaridadeEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static NivelEscolaridadeEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<NivelEscolaridadeEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	public static Optional<NivelEscolaridadeEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<NivelEscolaridadeEnum> stream() {
		return Stream.of(NivelEscolaridadeEnum.values());
	}

	private NivelEscolaridadeEnum(Integer codigo, String descricao) {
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
