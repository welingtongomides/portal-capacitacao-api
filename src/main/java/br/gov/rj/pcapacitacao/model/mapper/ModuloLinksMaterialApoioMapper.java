package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksRespDto;
import br.gov.rj.pcapacitacao.model.entity.ModuloLinksMaterialApoioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ModuloLinksMaterialApoioMapper extends BaseGenericObjectMapper {


    ModuloLinksRespDto toDto(ModuloLinksMaterialApoioEntity modulo);

    List<ModuloLinksRespDto> toDto(List<ModuloLinksMaterialApoioEntity> modulos);

    ModuloLinksMaterialApoioEntity toEntity(ModuloLinksReqDto modulo);

    List<ModuloLinksMaterialApoioEntity> toEntity(List<ModuloLinksReqDto> modulos);


}
