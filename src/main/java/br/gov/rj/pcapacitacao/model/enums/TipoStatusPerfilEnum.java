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
public enum TipoStatusPerfilEnum implements  BaseEnum,  Serializable {

	PENDENTE(1, "Pendente"), 
	APROVADO(2, "Aprovado"),
	REPROVADO(3, "Reprovado");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static TipoStatusPerfilEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoStatusPerfilEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static TipoStatusPerfilEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoStatusPerfilEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO, "TIPO_STATUS_PERFIL");
		}
		return null;
	}

	public static Optional<TipoStatusPerfilEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<TipoStatusPerfilEnum> stream() {
		return Stream.of(TipoStatusPerfilEnum.values());
	}

	private TipoStatusPerfilEnum(Integer codigo, String descricao) {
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
