package br.gov.rj.pcapacitacao.model.converter.http;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;
@Component
public class TipoStatusPerfilHttpEnumConverter implements Converter<String, TipoStatusPerfilEnum> {

    @Override
    public TipoStatusPerfilEnum convert(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }

        try {
            Integer codigo = Integer.valueOf(source);
            return TipoStatusPerfilEnum.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("Status inválido: " + source));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Status inválido: " + source);
        }
    }
}