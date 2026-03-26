package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksRespDto;
import br.gov.rj.pcapacitacao.model.entity.ModuloLinksVideosExternosEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ModuloLinksVideosExternosMapper extends BaseGenericObjectMapper {


    ModuloLinksRespDto toDto(ModuloLinksVideosExternosEntity modulo);

    List<ModuloLinksRespDto> toDto(List<ModuloLinksVideosExternosEntity> modulos);

    ModuloLinksVideosExternosEntity toEntity(ModuloLinksReqDto modulo);

    List<ModuloLinksVideosExternosEntity> toEntity(List<ModuloLinksReqDto> modulos);


}
