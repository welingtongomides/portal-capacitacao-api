package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.parametros.ParametroRespDto;
import br.gov.rj.pcapacitacao.model.entity.ParametroEntity;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", 
		unmappedTargetPolicy = ReportingPolicy.IGNORE, 
		injectionStrategy = InjectionStrategy.FIELD)
public abstract class ParametroMapper implements BaseGenericObjectMapper{
	
	public abstract ParametroRespDto toDto(ParametroEntity entity);
	
	public abstract ParametroEntity toEntity(ParametroRespDto dto);
	
	public abstract List<ParametroRespDto> toDtoList(List<ParametroEntity> entities);
	
	public abstract List<ParametroEntity> toEntityList(List<ParametroRespDto> dtos);
	
}
