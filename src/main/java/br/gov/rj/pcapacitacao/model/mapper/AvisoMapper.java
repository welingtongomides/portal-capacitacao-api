package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoArquivoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.AvisoArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AvisoMapper extends BaseGenericObjectMapper {


    @IterableMapping(qualifiedByName = "toMapNativeAviso")
    public List<AvisoItemRespDto> toMapNativeAviso(List<Object> list);

    @Named("toMapNativeAviso")
    @Mapping(target = "idAviso", expression = "java(toLong(value, 0))")
    @Mapping(target = "titulo", expression = "java(toString(value, 1))")
    @Mapping(target = "ordem", expression = "java(toLong(value, 2))")
    @Mapping(target = "publicado", expression = "java(toBooleanFromSimNao(value, 3))")
    public AvisoItemRespDto toMapNativeAviso(Object value);

    AvisoRespDto toDto(AvisoEntity entity);

    List<AvisoItemRespDto> toDto(List<AvisoEntity> entities);

    AvisoRespDto toDtoLoad(AvisoEntity entity);


    List<AvisoItemRespDto> toDtoLoad(List<AvisoEntity> entities);
}
