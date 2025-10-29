package br.gov.rj.pcapacitacao.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import java.util.Optional;

@JsonSerialize(using = TipoConteudoEnumSerializer.class)
@JsonDeserialize(using = TipoConteudoEnumDeserializer.class)
public enum TipoConteudoEnum {

    TEXTO(1, "Texto"),
    IMAGEM(2, "Imagem"),
    VIDEO(3, "Video"),
    ARQUIVO(4, "Arquivo");

    private Integer codigo;
    private String descricao;

    TipoConteudoEnum(Integer codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public static Optional<TipoConteudoEnum> of(String valor) {
        for (TipoConteudoEnum tipo : values()) {
            if (tipo.descricao.equalsIgnoreCase(valor)) {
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

    @JsonValue
    public Integer getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

}
