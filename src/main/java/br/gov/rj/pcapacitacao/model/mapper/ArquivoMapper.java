package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, injectionStrategy = InjectionStrategy.FIELD)
public abstract class ArquivoMapper implements BaseGenericObjectMapper {

	@IterableMapping(qualifiedByName = "toMapArquivoRespDto")
	public abstract List<ArquivoRespDto> toMapArquivoRespDto(List<ArquivoEntity> list);

	@Named("toMapArquivoRespDto")
	public ArquivoRespDto toMapArquivoRespDto(ArquivoEntity entity) {
		ArquivoRespDto arquivoRespDto = new ArquivoRespDto();
		arquivoRespDto.setId(entity.getId());
		arquivoRespDto.setNome(entity.getNome());
		arquivoRespDto.setDataCadastro(entity.getDataCadastro());
		arquivoRespDto.setTipo(entity.getTipo());
		arquivoRespDto.setIsTemporario(entity.getIsTemporario());
		return arquivoRespDto;
	}


}
