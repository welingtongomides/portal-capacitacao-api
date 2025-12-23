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
public enum TipoConteudoAulaEnum implements BaseEnum, Serializable {

    CONTEUDO(1, "Conteudo"),
    IMAGEM(2, "Imagem"),
    MATERIAL_APOIO(3, "Material Apoio"),
    PPTX(4, "Upload PPTX");

    private final Integer codigo;
    private final String descricao;

    public static Optional<TipoConteudoAulaEnum> of(String valor) {
        for (TipoConteudoAulaEnum tipo : values()) {
            if (tipo.name().equalsIgnoreCase(valor)) {
                return Optional.of(tipo);
            }
        }
        return Optional.empty();
    }

    @JsonCreator
    public static TipoConteudoAulaEnum forValue(final @JsonProperty Integer value) {
        if (value == null) {
            return null;
        }
        try {
            Optional<TipoConteudoAulaEnum> enumValue = findByCodigo(value);
            if (enumValue.isPresent()) {
                return enumValue.get();
            }else{
                throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO, "TIPO_CONTEUDO_AULA");
            }
        } catch (Exception e) {
            throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO,  "TIPO_CONTEUDO_AULA");
        }
    }

    public static Optional<TipoConteudoAulaEnum> findByCodigo(final Integer codigo) {
        return stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
    }

    public static Stream<TipoConteudoAulaEnum> stream() {
        return Stream.of(TipoConteudoAulaEnum.values());
    }

    @JsonValue
    public DominioDto getDominio() {
        return new DominioDto(this.name(), this.getCodigo(), this.getDescricao());
    }

}
