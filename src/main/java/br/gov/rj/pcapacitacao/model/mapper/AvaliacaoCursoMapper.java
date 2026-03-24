package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.inscricao.ResultadoAvaliacaoRespDto;
import br.gov.rj.pcapacitacao.model.entity.AvaliacaoCursoEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AvaliacaoCursoMapper extends BaseGenericObjectMapper {
    @Mapping(target = "idInscricao", source = "inscricaoCurso.id")
    @Mapping(target = "idAvaliacao", source = "avaliacao.id")
    @Mapping(target = "tentativasRealizadas", source = "numeroTentativas")
    @Mapping(target = "notaCalculada", source = "valorNota")
    ResultadoAvaliacaoRespDto toDto(AvaliacaoCursoEntity aulaEntity);

    List<ResultadoAvaliacaoRespDto> toDto(List<AvaliacaoCursoEntity> aulas);
}
