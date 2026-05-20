package br.gov.rj.pcapacitacao.model.enums;

import java.io.Serializable;
import java.util.Optional;
import java.util.stream.Stream;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import br.gov.rj.pcapacitacao.config.annotations.Dominio;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.DominioException;
import br.gov.rj.pcapacitacao.model.dto.dominio.DominioDto;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@JsonSerialize
@JsonDeserialize
@Dominio
public enum TipoConteudoEnum implements BaseEnum, Serializable {

    TEXTO(1, "TEXTO"),
    IMAGEM(2, "IMAGEM"),
    VIDEO(3, "VIDEO"),
    ARQUIVO(4, "ARQUIVO"),
    PPTX(5, "PPTX"),
    APRESENTACAO(6, "APRESENTACAO");

    private final Integer codigo;
    private final String descricao;

    public static Optional<TipoConteudoEnum> of(Integer valor) {
        for (TipoConteudoEnum tipo : values()) {
            if (tipo.codigo.equals(valor)) {
                return Optional.of(tipo);
            }
        }
        return Optional.empty();
    }

    @JsonCreator
    public static TipoConteudoEnum forValue(final @JsonProperty Integer value) {
        if (value == null) {
            return null;
        }
        try {
            Optional<TipoConteudoEnum> enumValue = findByCodigo(value);
            if (enumValue.isPresent()) {
                return enumValue.get();
            }else{
                throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO, "TIPO_CONTEUDO");
            }
        } catch (Exception e) {
            throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO,  "TIPO_CONTEUDO");
        }
    }

    public static Optional<TipoConteudoEnum> findByCodigo(final Integer codigo) {
        return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
    }

    public static Stream<TipoConteudoEnum> stream() {
        return Stream.of(TipoConteudoEnum.values());
    }

    @JsonValue
    public DominioDto getDominio() {
        return new DominioDto(this.name(), this.getCodigo(), this.getDescricao());
    }

}
