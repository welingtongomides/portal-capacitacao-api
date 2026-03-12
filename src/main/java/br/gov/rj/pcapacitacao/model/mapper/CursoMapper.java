package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoCatalogoDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoReqDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoTipologiaRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.TipologiaCursoRespDto;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoTipologiaEntity;
import br.gov.rj.pcapacitacao.model.entity.TipologiaTrilhaEntity;
import br.gov.rj.pcapacitacao.model.enums.ModalidadeCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoInscricaoCursoEnum;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        uses = { CursoContaMapper.class })
public interface CursoMapper extends BaseGenericObjectMapper {

    @IterableMapping(qualifiedByName = "toCursoTipologiaList")
    List<CursoTipologiaRespDto> toCursoTipologiaList(List<Object> list);

    @Named("toCursoTipologiaList")
    @Mapping(target = "idCurso", expression = "java(toLong(value, 0))")
    @Mapping(target = "tituloCurso", expression = "java(toString(value, 1))")
    @Mapping(target = "cargaHoraria", expression = "java(toLong(value, 2))")
    @Mapping(target = "idTipologia", expression = "java(toLong(value, 3))")
    CursoTipologiaRespDto toCursoTipologiaList(Object value);

    @Mapping(target = "tipologias", ignore = true)
    @Mapping(target = "mantenedores", ignore = true)
    @Mapping(target = "idContaCriador", ignore = true)
    void updateEntityFromDto(@MappingTarget CursoEntity entity, CursoReqDto dto);

    @Mapping(target = "mantenedores", source = "mantenedores")
    @Mapping(target = "numDiasBloqueioInscricao", source = "numDiasBloqueioInscricao")
    CursoRespDto toDto(CursoEntity curso);

    TipologiaCursoRespDto toDto(TipologiaTrilhaEntity entity);

    @Mapping(target = "id", source = "tipologia.id")
    @Mapping(target = "titulo", source = "tipologia.titulo")
    TipologiaCursoRespDto toDto(CursoTipologiaEntity entity);

    List<CursoRespDto> toDto(List<CursoEntity> cursos);

    @Mapping(target = "arquivoImagemCapa.id", source = "idArquivoImagemCapa")
    @Mapping(target = "mantenedores", ignore = true)
    CursoEntity toEntity(CursoReqDto curso);

    List<CursoEntity> toEntity(List<CursoReqDto> cursos);

    @IterableMapping(qualifiedByName = "toMapNativeCursos")
    List<CursoRespDto> toMapNativeCursos(List<Object> list);

    @Named("toMapNativeCursos")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "tituloCurso", expression = "java(toString(value, 1))")
    @Mapping(target = "statusCurso", expression = "java(mapStatusCurso(value, 2))")
    @Mapping(target = "cargaHoraria", expression = "java(toInteger(value, 3))")
    @Mapping(target = "publicado", expression = "java(toBooleanFromSimNao(value, 4))")
    @Mapping(target = "modalidade", expression = "java(mapModalidadeCursoEnum(value, 5))")
    @Mapping(target = "prazoConclusao", expression = "java(toInteger(value, 6))")
    @Mapping(target = "tipoInscricao", expression = "java(mapTipoInscricao(value, 7))")
    @Mapping(target = "suspensaoAbandono", expression = "java(toBooleanFromSimNao(value, 8))")
    @Mapping(target = "periodoCancelamento", expression = "java(toInteger(value, 9))")
    @Mapping(target = "descricaoCurso", expression = "java(fromClobToString(value, 10))")
    @Mapping(target = "conteudo", expression = "java(fromClobToString(value, 11))")
    @Mapping(target = "arquivoImagemCapa", expression = "java(mapArquivoCompletoNative(value))")
    CursoRespDto toMapNativeCursos(Object value);

    @IterableMapping(qualifiedByName = "toMapCursoItemList")
    List<CursoItemRespDto> toMapCursoItemList(List<Object> list);

    @Named("toMapCursoItemList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "tituloCurso", expression = "java(toString(value, 1))")
    CursoItemRespDto toMapCursoItemList(Object value);

    @Named("mapArquivoCompletoNative")
    default ArquivoRespDto mapArquivoCompletoNative(Object value) {

        Long id = toLong(value, 12);
        if (id == null) return null;

        ArquivoRespDto dto = new ArquivoRespDto();
        dto.setId(id);
        dto.setNome(toString(value, 13));
        dto.setDataCadastro(toLocalDateTime(value, 14));
        dto.setTipo(mapTipoArquivoEnum(value, 15));
        dto.setIsTemporario(toBooleanFromNull(value, 16));
        dto.setTamanho(toLong(value, 17));

        return dto;
    }

    default TipoArquivoEnum mapTipoArquivoEnum(Object value, int index) {
        Integer codigo = toInteger(value, index);
        return codigo == null ? null : TipoArquivoEnum.forValue(codigo);
    }

    @Named("mapTipoInscricao")
    default TipoInscricaoCursoEnum mapTipoInscricao(Object codigo, Integer pos) {
        final Object obj = toObject(codigo, pos);
        return TipoInscricaoCursoEnum.forValue((Integer) obj);
    }

    @Named("mapStatusCurso")
    default StatusCursoEnum mapStatusCurso(Object codigo, Integer pos) {
        final Object obj = toObject(codigo, pos);
        return StatusCursoEnum.forValue((Integer) obj);
    }

    @Named("mapModalidadeCursoEnum")
    default ModalidadeCursoEnum mapModalidadeCursoEnum(Object codigo, Integer pos) {
        final Object obj = toObject(codigo, pos);
        return ModalidadeCursoEnum.forValue((Integer) obj);
    }

    // Converte um Long em uma CursoTipologiaEntity
    default CursoTipologiaEntity map(Long idTipologia) {
        if (idTipologia == null) return null;
        CursoTipologiaEntity entity = new CursoTipologiaEntity();

        TipologiaTrilhaEntity tipologia = new TipologiaTrilhaEntity();
        tipologia.setId(idTipologia);

        entity.setTipologia(tipologia);
        return entity;
    }

    // Converte List<Long> → List<CursoTipologiaEntity>
    default List<CursoTipologiaEntity> mapTipologias(List<Long> ids) {
        if (ids == null) return null;
        return ids.stream()
                .map(this::map) // usa o método acima
                .collect(Collectors.toList());
    }
    
    @IterableMapping(qualifiedByName = "toMapNativeCursoCatalogo")
    List<CursoCatalogoDto> toMapNativeCursoCatalogo(List<Object> list);
    
    @Named("toMapNativeCursoCatalogo")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "tituloCurso", expression = "java(toString(value, 1))")
    @Mapping(target = "descricaoCurso", expression = "java(toString(value, 2))")
    @Mapping(target = "prazoConclusao", expression = "java(toInteger(value, 3))")
    @Mapping(target = "cargaHoraria", expression = "java(toInteger(value, 4))")
    @Mapping(target = "tipoInscricao", expression = "java(mapTipoInscricao(value, 5))")
    @Mapping(target = "modalidade", expression = "java(mapModalidadeCursoEnum(value, 6))")
    @Mapping(target = "statusCurso", expression = "java(mapStatusCurso(value, 7))")
    @Mapping(target = "idArquivoImagemCapa", expression = "java(toLong(value, 8))")
    @Mapping(target = "nota", expression = "java(toBigDecimal(value, 9))")
    @Mapping(target = "favoritado", expression = "java(toBooleanFromSimNao(value, 10))")
    CursoCatalogoDto toMapNativeCursoCatalogo(Object value);
}
