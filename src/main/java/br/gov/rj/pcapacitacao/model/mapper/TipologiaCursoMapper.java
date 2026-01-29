package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaReqDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaRespDto;
import br.gov.rj.pcapacitacao.model.entity.TipologiaTrilhaEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TipologiaCursoMapper extends BaseGenericObjectMapper {
    @IterableMapping(qualifiedByName = "toMapNativeItemList")
    List<TipologiaItemListRespDto> toMapNativeItemList(List<Object> list);

    @Named("toMapNativeItemList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "titulo", expression = "java(toString(value, 1))")
    TipologiaItemListRespDto toMapNativeItemList(Object value);

    @IterableMapping(qualifiedByName = "toMapNativeTipologiaTrilha")
    List<TipologiaRespDto> toMapNativeTipologiaTrilha(List<Object> list);

    @Named("toMapNativeTipologiaTrilha")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "titulo", expression = "java(toString(value, 1))")
    @Mapping(target = "ordenacao", expression = "java(toLong(value, 2))")
    @Mapping(target = "publicado", expression = "java(toBooleanFromSimNao(value, 3))")
    TipologiaRespDto toMapNativeTipologiaTrilha(Object value);

    TipologiaRespDto toDto(TipologiaTrilhaEntity entity);
    TipologiaTrilhaEntity toEntity(TipologiaReqDto dto);

    List<TipologiaRespDto> toDto(List<TipologiaTrilhaEntity> entities);

    void updateEntityFromDto(@MappingTarget TipologiaTrilhaEntity entity, TipologiaReqDto dto);
}
