package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import br.gov.rj.pcapacitacao.model.dto.avaliacao.QuestaoSemRespostaRespDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.avaliacao.QuestaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.QuestaoRespDto;
import br.gov.rj.pcapacitacao.model.entity.QuestaoEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface QuestaoMapper {

    void updateEntityFromDto(@MappingTarget QuestaoEntity entity, QuestaoReqDto dto);

    QuestaoEntity toEntity(QuestaoReqDto modulo);
    List<QuestaoEntity> toEntity(List<QuestaoReqDto> modulos);

    @Mapping(target = "idAvaliacao", source = "avaliacao.id")
    QuestaoRespDto toDto(QuestaoEntity entity);
    List<QuestaoRespDto> toDto(List<QuestaoEntity> entities);

    QuestaoSemRespostaRespDto toDtoSemResposta(QuestaoEntity entity);
    List<QuestaoSemRespostaRespDto> toDtoSemResposta(List<QuestaoEntity> entities);

}
