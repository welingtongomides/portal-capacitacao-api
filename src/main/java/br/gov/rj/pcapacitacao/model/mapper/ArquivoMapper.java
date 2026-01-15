package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, injectionStrategy = InjectionStrategy.FIELD)
public abstract class ArquivoMapper implements BaseGenericObjectMapper {

	@IterableMapping(qualifiedByName = "toMapArquivoRespDto")
	public abstract List<ArquivoRespDto> toMapArquivoRespDto(List<ArquivoEntity> list);

	@Named("toMapArquivoRespDto")
	public abstract ArquivoRespDto toMapArquivoRespDto(ArquivoEntity entity);

}
