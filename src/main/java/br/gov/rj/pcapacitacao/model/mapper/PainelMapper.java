package br.gov.rj.pcapacitacao.model.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PainelMapper extends BaseGenericObjectMapper {

}
