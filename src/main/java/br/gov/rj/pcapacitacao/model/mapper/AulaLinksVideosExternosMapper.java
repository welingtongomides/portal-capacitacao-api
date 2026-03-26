package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.aula.AulaLinksReqDto;
import br.gov.rj.pcapacitacao.model.dto.aula.AulaLinksRespDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksRespDto;
import br.gov.rj.pcapacitacao.model.entity.AulaLinksVideosExternosEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloLinksVideosExternosEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AulaLinksVideosExternosMapper extends BaseGenericObjectMapper {


    AulaLinksRespDto toDto(AulaLinksVideosExternosEntity modulo);

    List<AulaLinksRespDto> toDto(List<AulaLinksVideosExternosEntity> modulos);

    AulaLinksVideosExternosEntity toEntity(AulaLinksReqDto modulo);

    List<AulaLinksVideosExternosEntity> toEntity(List<AulaLinksReqDto> modulos);


}
