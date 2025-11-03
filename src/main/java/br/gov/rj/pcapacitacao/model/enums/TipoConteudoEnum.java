package br.gov.rj.pcapacitacao.model.enums;

import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@JsonSerialize(using = TipoConteudoEnumSerializer.class)
@JsonDeserialize(using = TipoConteudoEnumDeserializer.class)
public enum TipoConteudoEnum {

    TEXTO("TEXTO"),
    IMAGEM("IMAGEM"),
    VIDEO("VIDEO"),
    ARQUIVO("ARQUIVO");

    private final String valor;

    TipoConteudoEnum(String descricao) {
        this.valor = descricao;
    }

    @JsonValue
    public String getValor() {
        return valor;
    }

    public static Optional<TipoConteudoEnum> of(String valor) {
        for (TipoConteudoEnum tipo : values()) {
            if (tipo.valor.equalsIgnoreCase(valor)) {
                return Optional.of(tipo);
            }
        }
        return Optional.empty();
    }

    @JsonCreator
    public static TipoConteudoEnum fromValor(String valor) {
        return of(valor).orElseThrow(() ->
                new IllegalArgumentException("Tipo de conteúdo inválido: " + valor));
    }

}
