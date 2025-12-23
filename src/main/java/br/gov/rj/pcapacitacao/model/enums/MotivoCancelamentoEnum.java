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
public enum MotivoCancelamentoEnum implements  BaseEnum,  Serializable {

	ENGANO(1, "Me inscrevi por engano"),
	SEM_TEMPO(2, "Estou sem tempo para concluir as atividades nesse momento"),
	NAO_ATENDEU(3, "Não atendeu minhas expectativas"),
	NAO_TRABALHO(4, "Não trabalho mais na área de gestão de pessoas"),
	OUTRO(5, "Outro motivo");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static MotivoCancelamentoEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<MotivoCancelamentoEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static MotivoCancelamentoEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<MotivoCancelamentoEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO, "STATUS_CURSO");
		}
		return null;
	}

	public static Optional<MotivoCancelamentoEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<MotivoCancelamentoEnum> stream() {
		return Stream.of(MotivoCancelamentoEnum.values());
	}

	private MotivoCancelamentoEnum(Integer codigo, String descricao) {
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
