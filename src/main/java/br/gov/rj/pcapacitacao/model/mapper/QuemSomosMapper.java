package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoReqDto;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.BlocoQuemSomosReqDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.BlocoQuemSomosRespDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosReqDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.BlocoQuemSomosEntity;
import br.gov.rj.pcapacitacao.model.entity.QuemSomosEntity;
import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoEnum;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, injectionStrategy = InjectionStrategy.FIELD)
public abstract class QuemSomosMapper implements BaseGenericObjectMapper {

	@IterableMapping(qualifiedByName = "toMapNativeQuemSomos")
	public abstract List<QuemSomosDto> toMapNativeQuemSomos(List<Object> list);

	@Named("toMapNativeQuemSomos")
	@Mapping(target = "id", expression = "java(toLong(value, 0))")
	@Mapping(target = "publicado", expression = "java(toBooleanFromSimNao(value, 1))")
	@Mapping(target = "ordenacao", expression = "java(toInteger(value, 2))")
	@Mapping(target = "dataCriacao", expression = "java(toLocalDateTime(value, 3))")
	@Mapping(target = "dataAtualizacao", expression = "java(toLocalDateTime(value, 4))")
	@Mapping(target = "titulo", expression = "java(toString(value, 5))")
	public abstract QuemSomosDto toMapNativeQuemSomos(Object value);

	public abstract QuemSomosEntity toEntity(QuemSomosReqDto dto);

	@Mapping(target = "blocos", ignore = true)
	public abstract QuemSomosEntity toEntitySemBlocos(QuemSomosReqDto dto);

	public abstract BlocoQuemSomosEntity toEntity(BlocoQuemSomosReqDto dto);

	public abstract List<BlocoQuemSomosEntity> toBlocoList(List<BlocoQuemSomosReqDto> dto);

	public abstract ArquivoEntity toEntity(ArquivoReqDto dto);

	public abstract List<ArquivoEntity> toArquivoList(List<ArquivoReqDto> dtos);

	public abstract QuemSomosRespDto toQuemSomosRespDto(QuemSomosEntity dto);

	public abstract List<QuemSomosRespDto> toQuemSomosRespDto(List<QuemSomosEntity> dtoList);

	public void updateEntitySemBlocosFromDto(QuemSomosReqDto quemSomosReqDto, QuemSomosEntity quemSomosEntity) {
		quemSomosEntity.setId(quemSomosReqDto.getId());
		quemSomosEntity.setTitulo(quemSomosReqDto.getTitulo());
		quemSomosEntity.setDescricao(quemSomosReqDto.getDescricao());
		quemSomosEntity.setPublicado(quemSomosReqDto.getPublicado());
		quemSomosEntity.setOrdenacao(quemSomosReqDto.getOrdenacao());
		quemSomosEntity.setOrdenacao(quemSomosReqDto.getOrdenacao());
		quemSomosEntity.setOrdenacao(quemSomosReqDto.getOrdenacao());
	}

	//quem somos público
	@IterableMapping(qualifiedByName = "toQuemSomosList")
	public abstract List<QuemSomosRespDto> toQuemSomosList(List<Object> list);

	@Named("toQuemSomosList")
	@Mapping(target = "id", expression = "java(toLong(value, 0))")
	@Mapping(target = "titulo", expression = "java(toString(value, 1))")
	@Mapping(target = "descricao", expression = "java(toString(value, 2))")
	public abstract QuemSomosRespDto toQuemSomosList(Object value);

	@IterableMapping(qualifiedByName = "toQuemSomosBlocoList")
	public abstract List<BlocoQuemSomosRespDto> toQuemSomosBlocoList(List<Object> list);

	@Named("toQuemSomosBlocoList")
	@Mapping(target = "id", expression = "java(toLong(value, 0))")
	@Mapping(target = "titulo", expression = "java(toString(value, 1))")
	@Mapping(target = "descricao", expression = "java(fromClobToString(value, 2))")
	@Mapping(target = "tipo", expression = "java(mapTipoConteudoEnum(value, 3))")
	@Mapping(target = "exibirNaPagina", expression = "java(toBooleanFromSimNao(value, 4))")
	public abstract BlocoQuemSomosRespDto toQuemSomosBlocoList(Object value);

	@IterableMapping(qualifiedByName = "toQuemSomosArquivoList")
	public abstract List<ArquivoRespDto> toQuemSomosArquivoList(List<Object> list);

	@Named("toQuemSomosArquivoList")
	@Mapping(target = "id", expression = "java(toLong(value, 0))")
	@Mapping(target = "nome", expression = "java(toString(value, 1))")
	@Mapping(target = "tipo", expression = "java(mapTipoArquivoEnum(value, 2))")
	@Mapping(target = "imagem", expression = "java(toByteArray(value, 3))")
	public abstract ArquivoRespDto toQuemSomosArquivoList(Object value);

	@Named("mapTipoConteudoEnum")
	TipoConteudoEnum mapTipoConteudoEnum(Object value, int index) {
		String codigo = toString(value, index);
		return codigo == null ? null : TipoConteudoEnum.of(codigo).orElse(null);
	}

	@Named("mapTipoArquivoEnum")
	TipoArquivoEnum mapTipoArquivoEnum(Object value, int index) {
		Integer codigo = toInteger(value, index);
		return codigo == null ? null : TipoArquivoEnum.forValue(codigo);
	}

}
