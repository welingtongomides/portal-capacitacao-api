package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.comentario.ComentarioRespDto;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ComentarioMapper extends BaseGenericObjectMapper {
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "nome", expression = "java(toString(value, 1))")
    @Mapping(target = "cpf", expression = "java(toString(value, 2))")
    @Mapping(target = "dataComentario", expression = "java(toLocalDateTime(value, 3))")
    @Mapping(target = "valorNota", expression = "java(toInteger(value, 4))")
    @Mapping(target = "comentario", expression = "java(toString(value, 5))")
    ComentarioRespDto toComentarioResp(Object value);

    //painel comentários
    @IterableMapping(qualifiedByName = "toComentarioItemResp")
    List<ComentarioRespDto> toComentarioItemResp(List<Object> list);

    @Named("toComentarioItemResp")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "nome", expression = "java(toString(value, 1))")
    @Mapping(target = "cpf", expression = "java(toString(value, 2))")
    @Mapping(target = "dataComentario", expression = "java(toLocalDateTime(value, 3))")
    @Mapping(target = "valorNota", expression = "java(toInteger(value, 4))")
    @Mapping(target = "comentario", expression = "java(toString(value, 5))")
    ComentarioRespDto toComentarioItemResp(Object value);
}
