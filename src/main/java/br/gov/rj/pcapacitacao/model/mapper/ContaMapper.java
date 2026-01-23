package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.conta.ContaCursoFavoritoRespDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaListDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaPerfilListDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaRespDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioRespDto;
import br.gov.rj.pcapacitacao.model.entity.ContaCursoFavoritoEntity;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, injectionStrategy = InjectionStrategy.FIELD)
public interface ContaMapper extends BaseGenericObjectMapper {

    public abstract ContaEntity toEntity(ContaReqDto dto);
    

    
    @InheritInverseConfiguration(name = "toDto")
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(@MappingTarget ContaEntity entity, ContaReqDto dto);
    
    public abstract ContaRespDto toDto(ContaEntity entity);
    public abstract List<ContaRespDto> toDtoList(List<ContaEntity> entity);

    @IterableMapping(qualifiedByName = "toMapNativeContaPerfil")
    List<ContaPerfilListDto> toMapNativeContaPerfil(List<Object> list); 

    @IterableMapping(qualifiedByName = "toMapNativeConta")
    List<ContaListDto> toMapNativeConta(List<Object> list); 
    
    @Named("toMapContaItemList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "cpf", expression = "java(toString(value, 1))")
    @Mapping(target = "nome", expression = "java(toString(value, 2))")
    public UsuarioRespDto toMapContaItemList(Object value);
    
    @IterableMapping(qualifiedByName = "toMapContaItemList")
    public List<UsuarioRespDto> toMapContaItemList(List<Object> list);
    
    @Named("toMapNativeContaPerfil")
    @Mapping(target = "nomeUsuario", expression = "java(toString(value, 0))")
    @Mapping(target = "emailUsuario", expression = "java(toString(value, 1))")  
    @Mapping(target = "cpf", expression = "java(toString(value, 2))")  
    @Mapping(target = "idConta", expression = "java(toLong(value, 3))")
    @Mapping(target = "idContaPerfil", expression = "java(toLong(value, 4))")
    @Mapping(target = "idKeyCloak", expression = "java(toString(value, 5))")  
    @Mapping(target = "status", expression = "java(mapTipoStatusPerfilEnum(value, 6))")
    @Mapping(target = "habilitado", expression = "java(toBooleanFromSimNao(value, 7))")
    @Mapping(target = "dataCadastro", expression = "java(toLocalDate(value, 8))")
    @Mapping(target = "dataAprovacao", expression = "java(toLocalDate(value, 9))")
    @Mapping(target = "dataReprovacao", expression = "java(toLocalDate(value, 10))") 
    ContaPerfilListDto toMapNativeContaPerfil(Object value);
    
    @Named("toMapNativeConta")
    @Mapping(target = "idConta", expression = "java(toLong(value, 0))")
    @Mapping(target = "idKeyCloak", expression = "java(toString(value, 1))")  
    @Mapping(target = "nomeUsuario", expression = "java(toString(value, 2))")
    @Mapping(target = "emailUsuario", expression = "java(toString(value, 3))")  
    @Mapping(target = "cpf", expression = "java(toString(value, 4))")  
    @Mapping(target = "habilitado", expression = "java(toBooleanFromSimNao(value, 5))")
    @Mapping(target = "dataCadastro", expression = "java(toLocalDate(value, 6))")
    ContaListDto toMapNativeConta(Object value);
    
    @Named("mapTipoStatusPerfilEnum")
    default TipoStatusPerfilEnum mapTipoStatusPerfilEnum(Object codigo, Integer pos) {
        final Object obj = toObject(codigo, pos);
        return TipoStatusPerfilEnum.forValue((Integer) obj);
    }
    
    public abstract ContaCursoFavoritoRespDto toDto(ContaCursoFavoritoEntity entity);

    
}
