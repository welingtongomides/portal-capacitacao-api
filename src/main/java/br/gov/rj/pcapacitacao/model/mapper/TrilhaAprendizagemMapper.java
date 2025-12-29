package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizadoArquivoRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizadoTipologiaRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemReqDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemRespDto;
import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizadoArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizadoTipologiaEntity;
import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizagemEntity;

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
    @Mapping(target = "curso", expression = "java(toString(value, 5))")
    TrilhaAprendizagemItemRespDto toMapNativeTrilha(Object value);

    List<TrilhaAprendizadoArquivoRespDto> toArquivosDto(List<TrilhaAprendizadoArquivoEntity> arquivos);

    TrilhaAprendizagemRespDto toDto(TrilhaAprendizagemEntity entity);
    TrilhaAprendizagemEntity toEntity(TrilhaAprendizagemReqDto dto);

    List<TrilhaAprendizadoTipologiaRespDto> toDto(List<TrilhaAprendizadoTipologiaEntity> tipologias);
    TrilhaAprendizadoArquivoRespDto toDto(TrilhaAprendizadoArquivoEntity entity);

    void updateEntityFromDto(@MappingTarget TrilhaAprendizagemEntity entity, TrilhaAprendizagemReqDto dto);

    //trilha externo
    @IterableMapping(qualifiedByName = "toTrilhaList")
    List<TrilhaAprendizagemItemRespDto> toTrilhaList(List<Object> list);

    @Named("toTrilhaList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "titulo", expression = "java(toString(value, 1))")
    @Mapping(target = "descricao", expression = "java(toString(value, 2))")
    @Mapping(target = "cargaHoraria", expression = "java(toInteger(value, 3))")
    @Mapping(target = "arquivo", expression = "java(toByteArray(value, 4))")
    TrilhaAprendizagemItemRespDto toTrilhaList(Object value);
}
