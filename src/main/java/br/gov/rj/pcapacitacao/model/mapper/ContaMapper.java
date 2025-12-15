package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioRespDto;
import org.mapstruct.*;

import br.gov.rj.pcapacitacao.model.dto.conta.ContaReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaRespDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, injectionStrategy = InjectionStrategy.FIELD)
public abstract class ContaMapper implements BaseGenericObjectMapper {

    @IterableMapping(qualifiedByName = "toMapContaItemList")
    public abstract List<UsuarioRespDto> toMapContaItemList(List<Object> list);

    @Named("toMapContaItemList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "cpf", expression = "java(toString(value, 1))")
    @Mapping(target = "nome", expression = "java(toString(value, 2))")
    public abstract UsuarioRespDto toMapContaItemList(Object value);

    public abstract ContaEntity toEntity(ContaReqDto dto);
    
    public abstract ContaRespDto toDto(ContaEntity entity);
	
}
