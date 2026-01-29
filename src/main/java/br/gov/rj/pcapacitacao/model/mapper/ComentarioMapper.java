package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.comentario.ComentarioRespDto;
import br.gov.rj.pcapacitacao.model.dto.comentario.ResumoComentarioRespDto;
import br.gov.rj.pcapacitacao.model.entity.FeedbackCursoEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ComentarioMapper extends BaseGenericObjectMapper {
    ComentarioRespDto toDto(FeedbackCursoEntity value);
    FeedbackCursoEntity toEntity(ComentarioRespDto dto);

    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "nome", expression = "java(toString(value, 1))")
    @Mapping(target = "cpf", expression = "java(toString(value, 2))")
    @Mapping(target = "dataAvaliacao", expression = "java(toLocalDateTime(value, 3))")
    @Mapping(target = "valorNota", expression = "java(toBigDecimal(value, 4))")
    @Mapping(target = "descricao", expression = "java(toString(value, 5))")
    ComentarioRespDto toComentarioResp(Object value);

    //painel comentários
    @IterableMapping(qualifiedByName = "toComentarioItemResp")
    List<ComentarioRespDto> toComentarioItemResp(List<Object> list);

    @Named("toComentarioItemResp")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "nome", expression = "java(toString(value, 1))")
    @Mapping(target = "cpf", expression = "java(toString(value, 2))")
    @Mapping(target = "dataAvaliacao", expression = "java(toLocalDateTime(value, 3))")
    @Mapping(target = "valorNota", expression = "java(toBigDecimal(value, 4))")
    @Mapping(target = "descricao", expression = "java(toString(value, 5))")
    ComentarioRespDto toComentarioItemResp(Object value);

    //resumo comentários
//    @IterableMapping(qualifiedByName = "toResumoDto")
//    List<ResumoComentarioRespDto> toResumoDto(List<Object> list);

    @Named("toResumoDto")
    @Mapping(target = "totalComentario", expression = "java(toLong(value, 0))")
    @Mapping(target = "notaMedia", expression = "java(toBigDecimal(value, 1))")
    ResumoComentarioRespDto toResumoDto(Object value);
}
