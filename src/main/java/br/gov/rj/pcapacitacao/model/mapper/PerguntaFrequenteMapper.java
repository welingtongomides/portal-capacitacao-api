package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteReqDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteRespDto;
import br.gov.rj.pcapacitacao.model.entity.PerguntaFrequenteEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PerguntaFrequenteMapper extends BaseGenericObjectMapper {
    @IterableMapping(qualifiedByName = "toMapNativePesquisaItemList")
    List<PerguntaFrequenteItemRespDto> toMapNativePesquisaItemList(List<Object> list);

    @Named("toMapNativePesquisaItemList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "pergunta", expression = "java(toString(value, 1))")
    @Mapping(target = "resposta", expression = "java(toString(value, 2))")
    PerguntaFrequenteItemRespDto toMapNativePesquisaItemList(Object value);

    @IterableMapping(qualifiedByName = "toMapNativePerguntaFrequente")
    List<PerguntaFrequenteRespDto> toMapNativePerguntaFrequente(List<Object> list);

    @Named("toMapNativePerguntaFrequente")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "pergunta", expression = "java(toString(value, 1))")
    @Mapping(target = "ordem", expression = "java(toLong(value, 2))")
    @Mapping(target = "publicado", expression = "java(toBooleanFromSimNao(value, 3))")
    PerguntaFrequenteRespDto toMapNativePerguntaFrequente(Object value);

    PerguntaFrequenteRespDto toDto(PerguntaFrequenteEntity entity);
    PerguntaFrequenteEntity toEntity(PerguntaFrequenteReqDto dto);
    PerguntaFrequenteEntity toEntity2(PerguntaFrequenteReqDto dto);

    List<PerguntaFrequenteRespDto> toDto(List<PerguntaFrequenteEntity> entities);

    void updateEntityFromDto(@MappingTarget PerguntaFrequenteEntity entity, PerguntaFrequenteReqDto dto);
}
