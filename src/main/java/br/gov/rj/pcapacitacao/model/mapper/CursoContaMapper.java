package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.curso.CursoContaRespDto;
import br.gov.rj.pcapacitacao.model.entity.CursoContaEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CursoContaMapper {

    @Mapping(target = "idConta", source = "conta.id")
    @Mapping(target = "nomeUsuario", source = "conta.nomeUsuario")
    CursoContaRespDto toDto(CursoContaEntity entity);

    List<CursoContaRespDto> toDto(List<CursoContaEntity> aulas);
}
