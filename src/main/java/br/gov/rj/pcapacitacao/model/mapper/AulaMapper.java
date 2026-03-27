package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.aula.AulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.aula.AulaRespDto;
import br.gov.rj.pcapacitacao.model.entity.AulaEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AulaMapper extends BaseGenericObjectMapper {
    @Mapping(target = "conteudos", ignore = true)
    @Mapping(target = "linksVideosExterno", ignore = true)
    void updateEntityFromDto(@MappingTarget AulaEntity entity, AulaReqDto dto);

	@Mapping(target = "conteudos", source = "conteudos")
	@Mapping(target = "linksVideosExterno", source = "linksVideosExterno")
    @Mapping(target = "idModulo", source = "modulo.id")
    AulaRespDto toDto(AulaEntity aulaEntity);
    List<AulaRespDto> toDto(List<AulaEntity> aulas);

    AulaEntity toEntity(AulaReqDto aula);
    List<AulaEntity> toEntity(List<AulaReqDto> aulas);
}
