package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.curso.CursoItemTrilhaRespDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CursoTrilhaMapper extends BaseGenericObjectMapper {

    @IterableMapping(qualifiedByName = "toMapItemList")
    List<CursoItemTrilhaRespDto> toMapItemList(List<Object> list);

    @Named("toMapItemList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "tituloCurso", expression = "java(toString(value, 1))")
    @Mapping(target = "cargaHoraria", expression = "java(toLong(value, 2))")
    @Mapping(target = "tipoInscricao", expression = "java(toInteger(value, 3))")
    @Mapping(target = "modalidade", expression = "java(toInteger(value, 4))")
    @Mapping(target = "statusCurso", expression = "java(toInteger(value, 5))")
    @Mapping(target = "descricao", expression = "java(fromClobToString(value, 6))")
    @Mapping(target = "prazoConclusao", expression = "java(toInteger(value, 7))")
    @Mapping(target = "imagem", expression = "java(toByteArray(value, 8))")
    @Mapping(target = "favoritado", expression = "java(toBooleanFromSimNao(value, 9))")
    CursoItemTrilhaRespDto toMapItemList(Object value);
}
