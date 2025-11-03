package br.gov.rj.pcapacitacao.model.mapper;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.conta.ContaReqDTO;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, injectionStrategy = InjectionStrategy.FIELD)
public abstract class ContaMapper implements BaseGenericObjectMapper {

    public abstract ContaEntity toEntity(ContaReqDTO dto);
	
}
