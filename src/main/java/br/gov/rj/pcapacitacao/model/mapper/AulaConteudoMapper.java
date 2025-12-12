package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.aula.AulaConteudoReqDto;
import br.gov.rj.pcapacitacao.model.entity.AulaConteudoEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AulaConteudoMapper extends BaseGenericObjectMapper {

    void updateEntityFromDto(@MappingTarget AulaConteudoEntity entity, AulaConteudoReqDto dto);

    AulaConteudoEntity toEntity(AulaConteudoReqDto dto);

    List<AulaConteudoEntity> toEntity(List<AulaConteudoReqDto> dtos);

}
