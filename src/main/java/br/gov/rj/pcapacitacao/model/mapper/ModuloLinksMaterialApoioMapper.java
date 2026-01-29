package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksRespDto;
import br.gov.rj.pcapacitacao.model.entity.ModuloLinksMaterialApoioEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ModuloLinksMaterialApoioMapper extends BaseGenericObjectMapper {


    ModuloLinksRespDto toDto(ModuloLinksMaterialApoioEntity modulo);

    List<ModuloLinksRespDto> toDto(List<ModuloLinksMaterialApoioEntity> modulos);

    ModuloLinksMaterialApoioEntity toEntity(ModuloLinksReqDto modulo);

    List<ModuloLinksMaterialApoioEntity> toEntity(List<ModuloLinksReqDto> modulos);


}
