package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoCursoRespDto;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface InscricaoCursoMapper extends BaseGenericObjectMapper {
    InscricaoCursoRespDto toDto(InscricaoCursoEntity entity);
}
