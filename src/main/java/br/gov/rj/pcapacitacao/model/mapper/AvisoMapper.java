package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoRespDto;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AvisoMapper extends BaseGenericObjectMapper {
    @IterableMapping(qualifiedByName = "toMapNativeAvisoList")
    List<AvisoItemListRespDto> toMapNativeAvisoList(List<Object> list);

    @Named("toMapNativeAvisoList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "titulo", expression = "java(toString(value, 1))")
    AvisoItemListRespDto toMapNativeAvisoList(Object value);

    @IterableMapping(qualifiedByName = "toMapNativeAviso")
    List<AvisoItemRespDto> toMapNativeAviso(List<Object> list);

    @Named("toMapNativeAviso")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "titulo", expression = "java(toString(value, 1))")
    @Mapping(target = "ordem", expression = "java(toLong(value, 2))")
    @Mapping(target = "publicado", expression = "java(toBooleanFromSimNao(value, 3))")
    AvisoItemRespDto toMapNativeAviso(Object value);

    AvisoRespDto toDto(AvisoEntity entity);

    AvisoEntity toEntity(AvisoReqDto dto);

    List<AvisoItemRespDto> toDto(List<AvisoEntity> entities);

    void updateEntityFromDto(@MappingTarget AvisoEntity entity, AvisoReqDto dto);
}
