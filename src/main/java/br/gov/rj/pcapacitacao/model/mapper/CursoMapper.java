package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.CursoTipologiaRespDto;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CursoMapper extends BaseGenericObjectMapper {

    @IterableMapping(qualifiedByName = "toCursoTipologiaList")
    List<CursoTipologiaRespDto> toCursoTipologiaList(List<Object> list);

    @Named("toCursoTipologiaList")
    @Mapping(target = "idCurso", expression = "java(toLong(value, 0))")
    @Mapping(target = "tituloCurso", expression = "java(toString(value, 1))")
    @Mapping(target = "cargaHoraria", expression = "java(toLong(value, 2))")
    @Mapping(target = "idTipologia", expression = "java(toLong(value, 3))")
    CursoTipologiaRespDto toCursoTipologiaList(Object value);

    CursoRespDto toDto(CursoEntity curso);
    List<CursoRespDto> toDto(List<CursoEntity> cursos);

}
