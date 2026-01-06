package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksRespDto;
import br.gov.rj.pcapacitacao.model.entity.ModuloLinksConteudoEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ModuloLinksConteudoMapper extends BaseGenericObjectMapper {


    ModuloLinksRespDto toDto(ModuloLinksConteudoEntity modulo);

    List<ModuloLinksRespDto> toDto(List<ModuloLinksConteudoEntity> modulos);

    ModuloLinksConteudoEntity toEntity(ModuloLinksReqDto modulo);

    List<ModuloLinksConteudoEntity> toEntity(List<ModuloLinksReqDto> modulos);


}
