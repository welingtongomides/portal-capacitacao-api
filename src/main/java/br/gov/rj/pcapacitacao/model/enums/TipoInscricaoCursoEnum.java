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
public enum TipoInscricaoCursoEnum implements  BaseEnum,  Serializable {

	QUALQUER_ALUNO(1, "Qualquer aluno"),
	SOMENTE_SERVIDOR_RJ(2, "Somente servidor RJ"),
	APROVACAO_INDIVIDUAL(3, "Aprovação individual");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static TipoInscricaoCursoEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoInscricaoCursoEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static TipoInscricaoCursoEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoInscricaoCursoEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO, "TIPO_INSCRICAO_CURSO");
		}
		return null;
	}

	public static Optional<TipoInscricaoCursoEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<TipoInscricaoCursoEnum> stream() {
		return Stream.of(TipoInscricaoCursoEnum.values());
	}

	private TipoInscricaoCursoEnum(Integer codigo, String descricao) {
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
