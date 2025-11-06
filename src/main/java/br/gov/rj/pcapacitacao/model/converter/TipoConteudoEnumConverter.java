package br.gov.rj.pcapacitacao.model.converter;

import br.gov.rj.pcapacitacao.model.enums.TipoConteudoEnum;
import jakarta.persistence.AttributeConverter;

public class TipoConteudoEnumConverter implements AttributeConverter<TipoConteudoEnum, String> {

    @Override
    public String convertToDatabaseColumn(TipoConteudoEnum atributo) {
        return (atributo != null) ? atributo.getDescricao() : null;
    }

    @Override
    public TipoConteudoEnum convertToEntityAttribute(String valor) {
        return TipoConteudoEnum.of(valor).orElse(null); // Retorna null se não encontrar valor correspondente
    }
}
