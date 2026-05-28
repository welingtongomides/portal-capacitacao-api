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
import br.gov.rj.pcapacitacao.model.dto.paginaaula.BlocoPaginaAulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.BlocoPaginaAulaRespDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaListaDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.BlocoPaginaAulaEntity;
import br.gov.rj.pcapacitacao.model.entity.PaginaAulaEntity;
import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoEnum;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, injectionStrategy = InjectionStrategy.FIELD)
public abstract class PaginaAulaMapper implements BaseGenericObjectMapper {

    // ---------- Pesquisa nativa (lista paginada) ----------

    @IterableMapping(qualifiedByName = "toMapNativePaginaAula")
    public abstract List<PaginaAulaDto> toMapNativePaginaAula(List<Object> list);

    @Named("toMapNativePaginaAula")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "idAula", expression = "java(toLong(value, 1))")
    @Mapping(target = "publicado", expression = "java(toBooleanFromSimNao(value, 2))")
    @Mapping(target = "ordenacao", expression = "java(toInteger(value, 3))")
    @Mapping(target = "dataCriacao", expression = "java(toLocalDateTime(value, 4))")
    @Mapping(target = "dataAtualizacao", expression = "java(toLocalDateTime(value, 5))")
    @Mapping(target = "titulo", expression = "java(toString(value, 6))")
    public abstract PaginaAulaDto toMapNativePaginaAula(Object value);

    // ---------- Lista resumida por aula (grid de edição de aula) ----------

    @IterableMapping(qualifiedByName = "toMapNativePaginaAulaLista")
    public abstract List<PaginaAulaListaDto> toMapNativePaginaAulaLista(List<Object> list);

    @Named("toMapNativePaginaAulaLista")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "idAula", expression = "java(toLong(value, 1))")
    @Mapping(target = "titulo", expression = "java(toString(value, 2))")
    @Mapping(target = "ordenacao", expression = "java(toInteger(value, 3))")
    @Mapping(target = "publicado", expression = "java(toBooleanFromSimNao(value, 4))")
    @Mapping(target = "apresentarNoMenu", expression = "java(toBooleanFromSimNao(value, 5))")
    public abstract PaginaAulaListaDto toMapNativePaginaAulaLista(Object value);

    // ---------- ReqDto -> Entity ----------

    @Mapping(target = "aula", ignore = true)
    public abstract PaginaAulaEntity toEntity(PaginaAulaReqDto dto);

    @Mapping(target = "aula", ignore = true)
    @Mapping(target = "blocos", ignore = true)
    public abstract PaginaAulaEntity toEntitySemBlocos(PaginaAulaReqDto dto);

    @Mapping(target = "paginaAula", ignore = true)
    public abstract BlocoPaginaAulaEntity toEntity(BlocoPaginaAulaReqDto dto);

    public abstract List<BlocoPaginaAulaEntity> toBlocoList(List<BlocoPaginaAulaReqDto> dto);

    public abstract ArquivoEntity toEntity(ArquivoReqDto dto);

    public abstract List<ArquivoEntity> toArquivoList(List<ArquivoReqDto> dtos);

    // ---------- Entity -> RespDto ----------

    @Mapping(target = "idAula", source = "aula.id")
    public abstract PaginaAulaRespDto toPaginaAulaRespDto(PaginaAulaEntity entity);

    public abstract List<PaginaAulaRespDto> toPaginaAulaRespDto(List<PaginaAulaEntity> entityList);

    public void updateEntitySemBlocosFromDto(PaginaAulaReqDto reqDto, PaginaAulaEntity entity) {
        entity.setId(reqDto.getId());
        entity.setTitulo(reqDto.getTitulo());
        entity.setDescricao(reqDto.getDescricao());
        entity.setPublicado(reqDto.getPublicado());
        entity.setApresentarNoMenu(reqDto.getApresentarNoMenu());
        entity.setOrdenacao(reqDto.getOrdenacao());
    }

    // ---------- Public/listagens via query nativa ----------

    @IterableMapping(qualifiedByName = "toPaginaAulaList")
    public abstract List<PaginaAulaRespDto> toPaginaAulaList(List<Object> list);

    @Named("toPaginaAulaList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "titulo", expression = "java(toString(value, 1))")
    @Mapping(target = "descricao", expression = "java(toString(value, 2))")
    public abstract PaginaAulaRespDto toPaginaAulaList(Object value);

    @IterableMapping(qualifiedByName = "toPaginaAulaBlocoList")
    public abstract List<BlocoPaginaAulaRespDto> toPaginaAulaBlocoList(List<Object> list);

    @Named("toPaginaAulaBlocoList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "titulo", expression = "java(toString(value, 1))")
    @Mapping(target = "descricao", expression = "java(fromClobToString(value, 2))")
    @Mapping(target = "tipo", expression = "java(mapTipoConteudoEnum(value, 3))")
    @Mapping(target = "exibirNaPagina", expression = "java(toBooleanFromSimNao(value, 4))")
    public abstract BlocoPaginaAulaRespDto toPaginaAulaBlocoList(Object value);

    @IterableMapping(qualifiedByName = "toPaginaAulaArquivoList")
    public abstract List<ArquivoRespDto> toPaginaAulaArquivoList(List<Object> list);

    @Named("toPaginaAulaArquivoList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "nome", expression = "java(toString(value, 1))")
    @Mapping(target = "tipo", expression = "java(mapTipoArquivoEnum(value, 2))")
    public abstract ArquivoRespDto toPaginaAulaArquivoList(Object value);

    // ---------- Helpers ----------

    @Named("mapTipoConteudoEnum")
    TipoConteudoEnum mapTipoConteudoEnum(Object value, int index) {
        Integer codigo = toInteger(value, index);
        return codigo == null ? null : TipoConteudoEnum.of(codigo).orElse(null);
    }

    @Named("mapTipoArquivoEnum")
    TipoArquivoEnum mapTipoArquivoEnum(Object value, int index) {
        Integer codigo = toInteger(value, index);
        return codigo == null ? null : TipoArquivoEnum.forValue(codigo);
    }
}
