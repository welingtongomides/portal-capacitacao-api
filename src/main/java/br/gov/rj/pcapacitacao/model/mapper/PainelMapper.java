package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import br.gov.rj.pcapacitacao.model.dto.painel.InscritosRespDto;
import br.gov.rj.pcapacitacao.model.enums.*;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.inscricao.AvaliacaoAnoItemDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PainelMapper extends BaseGenericObjectMapper {
    //painel avaliações
    @IterableMapping(qualifiedByName = "toAvaliacaoItemList")
    List<AvaliacaoAnoItemDto> toAvaliacaoItemList(List<Object> list);

    @Named("toAvaliacaoItemList")
    @Mapping(target = "numeroMes", expression = "java(toInteger(value, 0))")
    @Mapping(target = "valorNota", expression = "java(toBigDecimal(value, 1))")
    AvaliacaoAnoItemDto toAvaliacaoItemList(Object value);

    // painel: exporta tudo
    @IterableMapping(qualifiedByName = "toInscritosGeral")
    List<InscritosRespDto> toInscritosGeral(List<Object> list);

    @Named("toInscritosGeral")
    @Mapping(target = "nomeConta", expression = "java(toString(value, 0))")
    @Mapping(target = "cpf", expression = "java(toString(value, 1))")
    @Mapping(target = "email", expression = "java(toString(value, 2))")
    @Mapping(target = "cidade", expression = "java(toString(value, 3))")
    @Mapping(target = "pais", expression = "java(mapPaisEnum(value, 4))")
    @Mapping(target = "genero", expression = "java(mapGeneroEnum(value, 5))")
    @Mapping(target = "dataNascimento", expression = "java(toLocalDate(value, 6))")
    @Mapping(target = "escolaridade", expression = "java(mapEscolaridadeEnum(value, 7))")
    @Mapping(target = "vinculo", expression = "java(mapVinculoEnum(value, 8))")
    @Mapping(target = "esfera", expression = "java(mapEsferaEnum(value, 9))")
    @Mapping(target = "poder", expression = "java(mapPoderEnum(value, 10))")
    @Mapping(target = "orgao", expression = "java(toString(value, 11))")
    @Mapping(target = "ufOrgao", expression = "java(toString(value, 12))")
    @Mapping(target = "possuiFuncaoComissionada", expression = "java(toBooleanFromSimNao(value, 13))")
    @Mapping(target = "funcaoComissionada", expression = "java(toString(value, 14))")
    @Mapping(target = "nomeCurso", expression = "java(toString(value, 15))")
    @Mapping(target = "nomeTrilha", expression = "java(toString(value, 16))")
    @Mapping(target = "turma", expression = "java(toString(value, 17))")
    @Mapping(target = "andamento", expression = "java(mapAndamentoEnum(value, 18))")
    @Mapping(target = "dataInicio", expression = "java(toLocalDate(value, 19))")
    @Mapping(target = "dataConclusao", expression = "java(toLocalDate(value, 20))")
    InscritosRespDto toInscritosGeral(Object value);

    @Named("mapPaisEnum")
    default String mapPaisEnum(Object codigo, Integer pos) {
        final Object obj = toObject(codigo, pos);
        return PaisEnum.forValue((String) obj).getDescricao();
    }

    @Named("mapGeneroEnum")
    default String mapGeneroEnum(Object codigo, Integer pos) {
        final Object obj = toObject(codigo, pos);
        return TipoGeneroEnum.forValue((Integer) obj).getDescricao();
    }

    @Named("mapEscolaridadeEnum")
    default String mapEscolaridadeEnum(Object codigo, Integer pos) {
        final Object obj = toObject(codigo, pos);
        return TipoEscolaridadeEnum.forValue((Integer) obj).getDescricao();
    }

    @Named("mapVinculoEnum")
    default String mapVinculoEnum(Object codigo, Integer pos) {
        final Object obj = toObject(codigo, pos);
        return TipoVinculoEnum.forValue((Integer) obj).getDescricao();
    }

    @Named("mapEsferaEnum")
    default String mapEsferaEnum(Object codigo, Integer pos) {
        final Object obj = toObject(codigo, pos);
        return TipoEsferaEnum.forValue((Integer) obj).getDescricao();
    }

    @Named("mapPoderEnum")
    default String mapPoderEnum(Object codigo, Integer pos) {
        final Object obj = toObject(codigo, pos);
        return TipoPoderEnum.forValue((Integer) obj).getDescricao();
    }

    @Named("mapAndamentoEnum")
    default String mapAndamentoEnum(Object codigo, Integer pos) {
        final Object obj = toObject(codigo, pos);
        return StatusAndamentoCursoEnum.forValue((Integer) obj).getDescricao();
    }
}
