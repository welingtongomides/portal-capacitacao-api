package br.gov.rj.pcapacitacao.model.enums;

import java.io.Serializable;
import java.util.Optional;
import java.util.stream.Stream;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import br.gov.rj.pcapacitacao.config.annotations.Dominio;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.DominioException;
import br.gov.rj.pcapacitacao.model.dto.dominio.DominioDto;

@JsonSerialize
@JsonDeserialize
@Dominio
public enum TipoEscolaridadeEnum implements  BaseEnum,  Serializable {

	ELEMENTAR(1, "Elementar"), 
	FUNDAMENTAL(2, "Fundamental"),
	MEDIO(3, "Médio"),
	MEDIO_TECNICO(4, "Médio Técnico"),
	SUPERIOR(5, "Superior"),
	POS_GRADUACAO(6, "Pós-graduação"),
	MESTRADO(7, "Mestrado"),
	DOUTORADO(8, "Doutorado"),
	POS_DOUTORADO(9, "Pós-doutorado");
	
	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static TipoEscolaridadeEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoEscolaridadeEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static TipoEscolaridadeEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoEscolaridadeEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO, "TIPO_ESCOLARIDADE");
		}
		return null;
	}

	public static Optional<TipoEscolaridadeEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<TipoEscolaridadeEnum> stream() {
		return Stream.of(TipoEscolaridadeEnum.values());
	}

	private TipoEscolaridadeEnum(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public String getDescricao() {
		return descricao;
	}
	
	@JsonValue
    public DominioDto getDominio() {
        return new DominioDto(this.name(), this.getCodigo(), this.getDescricao());
    }
}
