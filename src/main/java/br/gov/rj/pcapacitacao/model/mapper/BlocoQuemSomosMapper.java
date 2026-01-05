package br.gov.rj.pcapacitacao.model.mapper;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.quemsomos.BlocoQuemSomosReqDto;
import br.gov.rj.pcapacitacao.model.entity.BlocoQuemSomosEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, injectionStrategy = InjectionStrategy.FIELD)
public abstract class BlocoQuemSomosMapper implements BaseGenericObjectMapper {

    public void updateBlocoFromDto(BlocoQuemSomosReqDto blocoDto, BlocoQuemSomosEntity bloco) {
        bloco.setId(blocoDto.getId());
        bloco.setTitulo(blocoDto.getTitulo());
        bloco.setDescricao(blocoDto.getDescricao());
        bloco.setTipo(blocoDto.getTipo());
        bloco.setOrdenacao(blocoDto.getOrdenacao());
        bloco.setPublicado(blocoDto.getPublicado());
        bloco.setExibirNaPagina(blocoDto.getExibirNaPagina());

    }


}
