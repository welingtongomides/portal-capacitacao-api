package br.gov.rj.pcapacitacao.model.enums;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

public class TipoConteudoEnumSerializer extends JsonSerializer<TipoConteudoEnum> {
	
    @Override
    public void serialize(TipoConteudoEnum value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        gen.writeString(value.getDescricao());
    }
    
}