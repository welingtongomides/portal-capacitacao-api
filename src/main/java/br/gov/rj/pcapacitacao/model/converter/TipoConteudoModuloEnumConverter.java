package br.gov.rj.pcapacitacao.model.converter;

import br.gov.rj.pcapacitacao.model.enums.TipoConteudoModuloEnum;
import jakarta.persistence.AttributeConverter;

public class TipoConteudoModuloEnumConverter implements AttributeConverter<TipoConteudoModuloEnum, String> {

    @Override
    public String convertToDatabaseColumn(TipoConteudoModuloEnum atributo) {
        return (atributo != null) ? atributo.getNome() : null;
    }

    @Override
    public TipoConteudoModuloEnum convertToEntityAttribute(String valor) {
        return TipoConteudoModuloEnum.of(valor).orElse(null); // Retorna null se não encontrar valor correspondente
    }
}
