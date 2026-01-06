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
public enum ModalidadeCursoEnum implements  BaseEnum,  Serializable {

	PRESENCIAL(1, "Presencial"),
	HIBRIDO(2, "Hibrido"),
	ONLINE(3, "Online");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static ModalidadeCursoEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<ModalidadeCursoEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static ModalidadeCursoEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<ModalidadeCursoEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO, "MODALIDADE_CURSO");
		}
		return null;
	}

	public static Optional<ModalidadeCursoEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<ModalidadeCursoEnum> stream() {
		return Stream.of(ModalidadeCursoEnum.values());
	}

	private ModalidadeCursoEnum(Integer codigo, String descricao) {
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
