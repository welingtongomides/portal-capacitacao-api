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
public enum StatusAndamentoCursoEnum implements  BaseEnum,  Serializable {

	NAOINICIADO(0, "Não iniciado"),
	INICIADO(1, "Iniciado"),
	EMANDAMENTO(2, "Em andamento"),
	CONCLUIDO(3, "Concluído"),
	CANCELADO(4, "Cancelado"),
	ABANDONO(5, "Suspensão por abandono");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static StatusAndamentoCursoEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<StatusAndamentoCursoEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static StatusAndamentoCursoEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<StatusAndamentoCursoEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO, "STATUS_ANDAMENTO_CURSO");
		}
		return null;
	}

	public static Optional<StatusAndamentoCursoEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<StatusAndamentoCursoEnum> stream() {
		return Stream.of(StatusAndamentoCursoEnum.values());
	}

	private StatusAndamentoCursoEnum(Integer codigo, String descricao) {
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
