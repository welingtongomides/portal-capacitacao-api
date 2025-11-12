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
public enum TipoVinculoEnum implements  BaseEnum,  Serializable {

	SERVIDOR_PUBLICO(1, "Servidor Público"), 
	EMPREGADO_PUBLICO(2, "Empregado Público"),
	CONTRATADO_TEMPORARIO(3, "Contratado Temporário"),
	MILITAR(4, "Militar"),
	CARGO_COMISSIONADO(5, "Cargo comissionado"),
	OUTRO_VINCULO_PUBLICO(6, "Outro vínculo com serviço público"),
	SEM_VINCULO_PUBLICO(7, "Sem vínculo com serviço público");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static TipoVinculoEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoVinculoEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static TipoVinculoEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoVinculoEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO, "TIPO_VINCULO");
		}
		return null;
	}

	public static Optional<TipoVinculoEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<TipoVinculoEnum> stream() {
		return Stream.of(TipoVinculoEnum.values());
	}

	private TipoVinculoEnum(Integer codigo, String descricao) {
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
