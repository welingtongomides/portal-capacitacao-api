package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksRespDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloRespDto;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloLinksEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ModuloLinksMapper extends BaseGenericObjectMapper {


    ModuloLinksRespDto toDto(ModuloLinksEntity modulo);

    List<ModuloLinksRespDto> toDto(List<ModuloLinksEntity> modulos);

    ModuloLinksEntity toEntity(ModuloLinksReqDto modulo);

    List<ModuloLinksEntity> toEntity(List<ModuloLinksReqDto> modulos);


}
