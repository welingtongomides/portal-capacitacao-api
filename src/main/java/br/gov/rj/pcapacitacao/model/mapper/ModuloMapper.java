package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloRespDto;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ModuloMapper extends BaseGenericObjectMapper {

    @Mapping(target = "conteudos", ignore = true)
    @Mapping(target = "linksConteudo", ignore = true)
    @Mapping(target = "linksVideosExterno", ignore = true)
    @Mapping(target = "linksMaterialApoio", ignore = true)
    void updateEntityFromDto(@MappingTarget ModuloEntity entity, ModuloReqDto dto);

    @Mapping(target = "linksConteudo", source = "linksConteudo")
    @Mapping(target = "linksVideosExterno", source = "linksVideosExterno")
    @Mapping(target = "linksMaterialApoio", source = "linksMaterialApoio")
    @Mapping(target = "conteudos", source = "conteudos")
    @Mapping(target = "idCurso", source = "curso.id")
    ModuloRespDto toDto(ModuloEntity modulo);

    List<ModuloRespDto> toDto(List<ModuloEntity> modulos);

    ModuloEntity toEntity(ModuloReqDto modulo);

    List<ModuloEntity> toEntity(List<ModuloReqDto> modulos);

    // lista de módulos
    @IterableMapping(qualifiedByName = "toModuloCursoItem")
    List<ModuloItemRespDto> toModuloCursoItem(List<Object> list);

    @Named("toModuloCursoItem")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "tituloModulo", expression = "java(toString(value, 1))")
    @Mapping(target = "quantAula", expression = "java(toInteger(value, 2))")
    ModuloItemRespDto toModuloCursoItem(Object value);

}
