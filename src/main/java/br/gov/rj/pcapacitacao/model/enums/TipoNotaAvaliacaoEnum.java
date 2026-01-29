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
public enum TipoNotaAvaliacaoEnum implements  BaseEnum,  Serializable {

	CONTEUDO(1, "Conteúdo apresentado"),
	FORMAAPRESENTACAO(2, "Forma de apresentação dos temas propostos"),
	CARGAHORARIA(3, "Carga Horária do Curso"),
	RELACAOEXPECTATIVA(4, "Relação entre o conteúdo abordado e a sua expectativa de aprendizado"),
	RELACAOGERAL(5, "Avaliação geral do curso");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static TipoNotaAvaliacaoEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoNotaAvaliacaoEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static TipoNotaAvaliacaoEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoNotaAvaliacaoEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO, "STATUS_ANDAMENTO_CURSO");
		}
		return null;
	}

	public static Optional<TipoNotaAvaliacaoEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<TipoNotaAvaliacaoEnum> stream() {
		return Stream.of(TipoNotaAvaliacaoEnum.values());
	}

	private TipoNotaAvaliacaoEnum(Integer codigo, String descricao) {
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
