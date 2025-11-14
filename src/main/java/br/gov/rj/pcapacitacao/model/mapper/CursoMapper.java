package br.gov.rj.pcapacitacao.model.mapper;

import br.gov.rj.pcapacitacao.model.dto.CursoReqDto;
import br.gov.rj.pcapacitacao.model.dto.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoRespDto;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.enums.ModalidadeCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusCursoEnum;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CursoMapper extends BaseGenericObjectMapper {

    CursoRespDto toDto(CursoEntity curso);
    List<CursoRespDto> toDto(List<CursoEntity> cursos);

    @Mapping(target = "arquivoImagemCapa.id", source = "idArquivoImagemCapa")
    CursoEntity toEntity(CursoReqDto curso);
    List<CursoEntity> toEntity(List<CursoReqDto> cursos);


    @IterableMapping(qualifiedByName = "toMapNativeCursos")
    List<CursoRespDto> toMapNativeCursos(List<Object> list);

    @Named("toMapNativeCursos")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "tituloCurso", expression = "java(toString(value, 1))")
    @Mapping(target = "cargaHoraria", expression = "java(toInteger(value, 1))")
    @Mapping(target = "publicado", expression = "java(toBooleanFromSimNao(value, 3))")
    CursoRespDto toMapNativeCursos(Object value);


}
