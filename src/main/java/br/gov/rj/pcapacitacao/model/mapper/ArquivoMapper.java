package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, injectionStrategy = InjectionStrategy.FIELD)
public abstract class ArquivoMapper implements BaseGenericObjectMapper {

	@IterableMapping(qualifiedByName = "toMapNativeArquivo")
	public abstract List<ArquivoRespDto> toMapNativeArquivo(List<Object> list);

	@Named("toMapNativeArquivo")
	@Mapping(target = "id", expression = "java(toLong(value, 0))")
	@Mapping(target = "nome", expression = "java(toString(value, 1))")
	@Mapping(target = "descricao", expression = "java(toString(value, 2))")
	@Mapping(target = "dataCadastro", expression = "java(toLocalDateTime(value, 3))")
	@Mapping(target = "url", expression = "java(toString(value, 4))")
	public abstract ArquivoRespDto toMapNativeArquivo(Object value);

	public ArquivoRespDto toDto(ArquivoEntity entity) {
		ArquivoRespDto arquivoRespDto = new ArquivoRespDto();
		arquivoRespDto.setDataCadastro(entity.getDataCadastro());
		arquivoRespDto.setDescricao(entity.getDescricao());
		arquivoRespDto.setId(entity.getId());
		arquivoRespDto.setNome(entity.getNome());
		return arquivoRespDto;
	}


}
