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
public enum StatusCursoEnum implements  BaseEnum,  Serializable {

	ABERTO(1, "Aberto"),
	EM_BREVE(2, "Em breve"),
	ENCERRADO(3, "Encerrado"),
	TURMA_COMPLETA(4, "Turma completa"),
	VAGAS_ESGOTADAS(5, "Vagas esgotadas");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static StatusCursoEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<StatusCursoEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static StatusCursoEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<StatusCursoEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO, "STATUS_CURSO");
		}
		return null;
	}

	public static Optional<StatusCursoEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<StatusCursoEnum> stream() {
		return Stream.of(StatusCursoEnum.values());
	}

	private StatusCursoEnum(Integer codigo, String descricao) {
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
