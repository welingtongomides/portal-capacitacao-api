package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoRespDto;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CursoMapper extends BaseGenericObjectMapper {

    CursoRespDto toDto(CursoEntity curso);
    List<CursoRespDto> toDto(List<CursoEntity> cursos);
}
