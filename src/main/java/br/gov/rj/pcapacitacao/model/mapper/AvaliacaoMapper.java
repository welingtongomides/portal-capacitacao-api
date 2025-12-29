package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvaliacaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvaliacaoRespDto;
import br.gov.rj.pcapacitacao.model.entity.AvaliacaoEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = QuestaoMapper.class)
public interface AvaliacaoMapper {

    @Mapping(target = "questoes", ignore = true)
    void updateEntityFromDto(@MappingTarget AvaliacaoEntity entity, AvaliacaoReqDto dto);

    AvaliacaoEntity toEntity(AvaliacaoReqDto modulo);
    List<AvaliacaoEntity> toEntity(List<AvaliacaoReqDto> modulos);

    @Mapping(target = "idModulo", source = "modulo.id")
    AvaliacaoRespDto toDto(AvaliacaoEntity entity);
    List<AvaliacaoRespDto> toDto(List<AvaliacaoEntity> entities);

}
