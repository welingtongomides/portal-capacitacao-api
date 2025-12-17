package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvaliacaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvaliacaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloConteudoReqDto;
import br.gov.rj.pcapacitacao.model.entity.AvaliacaoEntity;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloConteudoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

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
