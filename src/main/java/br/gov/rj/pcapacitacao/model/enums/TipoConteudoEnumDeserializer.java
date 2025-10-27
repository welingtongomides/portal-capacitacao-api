package br.gov.rj.pcapacitacao.model.enums;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

public class TipoConteudoEnumDeserializer extends JsonDeserializer<TipoConteudoEnum> {
    @Override
    public TipoConteudoEnum deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String valor = p.getText();
        return TipoConteudoEnum.fromValor(valor);
    }
}
