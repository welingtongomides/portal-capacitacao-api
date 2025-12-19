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
public enum TipoArquivoEnum implements  BaseEnum,  Serializable {

	IMAGEM(1, "Imagem"), 
	VIDEO(2, "Vídeo"),
	TEXTO(5, "Texto"),
	DOCUMENTO(3, "Documento"),
	AUDIO(4, "Áudio");

	private Integer codigo;

	private String descricao;

	@JsonCreator
	public static TipoArquivoEnum forValue(final Integer value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<TipoArquivoEnum> enumValue = findByCodigo(value);
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.MSG040);
		}
		return null;
	}

	public static Optional<TipoArquivoEnum> findByCodigo(final Integer codigo) {
		return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
	}

	public static Stream<TipoArquivoEnum> stream() {
		return Stream.of(TipoArquivoEnum.values());
	}

	private TipoArquivoEnum(Integer codigo, String descricao) {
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
