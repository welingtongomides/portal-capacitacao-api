package br.gov.rj.pcapacitacao.model.converter;

import br.gov.rj.pcapacitacao.model.enums.TipoConteudoAulaEnum;
import jakarta.persistence.AttributeConverter;

public class TipoConteudoAulaEnumConverter implements AttributeConverter<TipoConteudoAulaEnum, String> {

    @Override
    public String convertToDatabaseColumn(TipoConteudoAulaEnum atributo) {
        return (atributo != null) ? atributo.getNome() : null;
    }

    @Override
    public TipoConteudoAulaEnum convertToEntityAttribute(String valor) {
        return TipoConteudoAulaEnum.of(valor).orElse(null); // Retorna null se não encontrar valor correspondente
    }
}
