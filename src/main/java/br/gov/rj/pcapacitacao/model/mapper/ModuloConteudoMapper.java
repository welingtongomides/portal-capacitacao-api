package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.curso.CursoReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloConteudoReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksRespDto;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloConteudoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloLinksEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ModuloConteudoMapper extends BaseGenericObjectMapper {

    void updateEntityFromDto(@MappingTarget ModuloConteudoEntity entity, ModuloConteudoReqDto dto);

    ModuloConteudoEntity toEntity(ModuloConteudoReqDto modulo);
    List<ModuloConteudoEntity> toEntity(List<ModuloConteudoReqDto> modulos);


}
