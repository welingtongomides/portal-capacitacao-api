package br.gov.rj.pcapacitacao.model.mapper;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.paginaaula.BlocoPaginaAulaReqDto;
import br.gov.rj.pcapacitacao.model.entity.BlocoPaginaAulaEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, injectionStrategy = InjectionStrategy.FIELD)
public abstract class BlocoPaginaAulaMapper implements BaseGenericObjectMapper {

    public void updateBlocoFromDto(BlocoPaginaAulaReqDto blocoDto, BlocoPaginaAulaEntity bloco) {
        bloco.setId(blocoDto.getId());
        bloco.setTitulo(blocoDto.getTitulo());
        bloco.setDescricao(blocoDto.getDescricao());
        bloco.setTipo(blocoDto.getTipo());
        bloco.setOrdenacao(blocoDto.getOrdenacao());
        bloco.setPublicado(blocoDto.getPublicado());
        bloco.setExibirNaPagina(blocoDto.getExibirNaPagina());
    }
}
