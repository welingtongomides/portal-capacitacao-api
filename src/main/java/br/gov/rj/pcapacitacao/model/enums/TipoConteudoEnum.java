package br.gov.rj.pcapacitacao.model.enums;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.DominioException;
import br.gov.rj.pcapacitacao.model.dto.dominio.DominioDto;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;
import java.util.Optional;
import java.util.stream.Stream;

@Getter
@RequiredArgsConstructor
public enum TipoConteudoEnum implements  BaseEnum, Serializable {

    TEXTO(1, "TEXTO"),
    IMAGEM(2, "IMAGEM"),
    VIDEO(3, "VIDEO"),
    ARQUIVO(4, "ARQUIVO");

    private final Integer codigo;
    private final String descricao;

    public static Optional<TipoConteudoEnum> of(String valor) {
        for (TipoConteudoEnum tipo : values()) {
            if (tipo.descricao.equalsIgnoreCase(valor)) {
                return Optional.of(tipo);
            }
        }
        return Optional.empty();
    }

    @JsonCreator
    public static TipoArquivoEnum forValue(final @JsonProperty Integer value) {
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

    @JsonValue
    public DominioDto getDominio() {
        return new DominioDto(this.name(), this.getCodigo(), this.getDescricao());
    }

}
