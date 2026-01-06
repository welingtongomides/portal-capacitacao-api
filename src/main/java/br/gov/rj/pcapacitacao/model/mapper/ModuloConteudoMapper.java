package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloConteudoReqDto;
import br.gov.rj.pcapacitacao.model.entity.ModuloConteudoEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ModuloConteudoMapper extends BaseGenericObjectMapper {

    void updateEntityFromDto(@MappingTarget ModuloConteudoEntity entity, ModuloConteudoReqDto dto);

    ModuloConteudoEntity toEntity(ModuloConteudoReqDto modulo);

    List<ModuloConteudoEntity> toEntity(List<ModuloConteudoReqDto> modulos);

}
