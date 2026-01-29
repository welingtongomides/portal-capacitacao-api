package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.turma.TurmaReqDto;
import br.gov.rj.pcapacitacao.model.dto.turma.TurmaRespDto;
import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TurmaMapper extends BaseGenericObjectMapper {

    public abstract TurmaRespDto toDto(TurmaEntity entity);

    public abstract TurmaEntity toEntity(TurmaRespDto dto);

    public abstract TurmaEntity toEntity(TurmaReqDto dto);

    public abstract List<TurmaRespDto> toDtoList(List<TurmaEntity> entities);

    public abstract List<TurmaEntity> toEntityList(List<TurmaRespDto> dtos);

	public abstract void updateEntityFromDto(@MappingTarget TurmaEntity entity, TurmaReqDto dto);

	@Named("mapStatusTurma")
	default StatusTurmaEnum mapStatusTurma(Object codigo, Integer pos) {
		final Object obj = toObject(codigo, pos);
		return StatusTurmaEnum.forValue((Integer) obj);
	}
}
