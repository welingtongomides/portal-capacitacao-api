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
public enum TipoEsferaEnum implements  BaseEnum,  Serializable {

	FEDERAL(1, "Federal"), 
	ESTADUAL(2, "Estadual"),
	MUNICIPAL(3, "Municipal"),
	DISTRITAL(4, "Distrital");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static TipoEsferaEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoEsferaEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static TipoEsferaEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoEsferaEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO, "TIPO_ESFERA");
		}
		return null;
	}

	public static Optional<TipoEsferaEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<TipoEsferaEnum> stream() {
		return Stream.of(TipoEsferaEnum.values());
	}

	private TipoEsferaEnum(Integer codigo, String descricao) {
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
