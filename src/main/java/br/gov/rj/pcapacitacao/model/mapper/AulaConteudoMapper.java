package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.aula.AulaConteudoReqDto;
import br.gov.rj.pcapacitacao.model.entity.AulaConteudoEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AulaConteudoMapper extends BaseGenericObjectMapper {

    void updateEntityFromDto(@MappingTarget AulaConteudoEntity entity, AulaConteudoReqDto dto);

    AulaConteudoEntity toEntity(AulaConteudoReqDto dto);

    List<AulaConteudoEntity> toEntity(List<AulaConteudoReqDto> dtos);

}
