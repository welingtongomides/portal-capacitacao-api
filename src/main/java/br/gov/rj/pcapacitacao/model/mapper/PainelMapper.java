package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.inscricao.AvaliacaoAnoItemDto;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PainelMapper extends BaseGenericObjectMapper {

    //painel avaliações
    @IterableMapping(qualifiedByName = "toAvaliacaoItemList")
    List<AvaliacaoAnoItemDto> toAvaliacaoItemList(List<Object> list);

    @Named("toAvaliacaoItemList")
    @Mapping(target = "numeroMes", expression = "java(toInteger(value, 0))")
    @Mapping(target = "valorNota", expression = "java(toInteger(value, 1))")
    AvaliacaoAnoItemDto toAvaliacaoItemList(Object value);
}
