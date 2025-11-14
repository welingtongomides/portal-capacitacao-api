package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemReqDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemRespDto;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;
import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizagemEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TrilhaAprendizagemMapper extends BaseGenericObjectMapper {
    @IterableMapping(qualifiedByName = "toMapNativeTrilha")
    List<TrilhaAprendizagemItemRespDto> toMapNativeTrilha(List<Object> list);

    @Named("toMapNativeTrilha")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "titulo", expression = "java(toString(value, 1))")
    @Mapping(target = "descricao", expression = "java(toString(value, 2))")
    @Mapping(target = "ordenacao", expression = "java(toLong(value, 3))")
    @Mapping(target = "publicado", expression = "java(toBooleanFromSimNao(value, 4))")
    TrilhaAprendizagemItemRespDto toMapNativeTrilha(Object value);

    TrilhaAprendizagemRespDto toDto(TrilhaAprendizagemEntity entity);

    TrilhaAprendizagemEntity toEntity(TrilhaAprendizagemReqDto dto);

//    List<TrilhaAprendizagemItemRespDto> toDto(List<TrilhaAprendizagemEntity> entities);

    void updateEntityFromDto(@MappingTarget TrilhaAprendizagemEntity entity, TrilhaAprendizagemReqDto dto);
}
