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
public enum TipoGeneroEnum implements  BaseEnum,  Serializable {

	MASCULINO(1, "Masculino"), 
	FEMININO(2, "Feminino");
	//TRANSGENERO(3, "Transgênero"),
	//NAO_BINARIO(4, "Não binário"),
	//OUTRO(5, "Outro");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static TipoGeneroEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoGeneroEnum> enumValue = findByCodigo(Integer.valueOf(value));
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			//
		}
		return null;
	}

	@JsonCreator
	public static TipoGeneroEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoGeneroEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO);
		}
		return null;
	}

	public static Optional<TipoGeneroEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<TipoGeneroEnum> stream() {
		return Stream.of(TipoGeneroEnum.values());
	}

	private TipoGeneroEnum(Integer codigo, String descricao) {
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
