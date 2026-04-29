package br.gov.rj.pcapacitacao.model.mapper;

import java.util.List;

import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import br.gov.rj.pcapacitacao.model.dto.inscricao.CancelamentoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ItemProgressoDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.AlunoInscricaoRespDto;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface InscricaoCursoMapper extends BaseGenericObjectMapper {
    @IterableMapping(qualifiedByName = "toMapItemList")
    List<InscricaoItemListRespDto> toMapItemList(List<Object> list);

    @Named("toMapItemList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "idTurma", expression = "java(toLong(value, 1))")
    @Mapping(target = "andamento", expression = "java(toLong(value, 2))")
    @Mapping(target = "statusInscricao", expression = "java(toInteger(value, 3))")
    @Mapping(target = "idCurso", expression = "java(toLong(value, 4))")
    @Mapping(target = "tituloCurso", expression = "java(toString(value, 5))")
    @Mapping(target = "cargaHoraria", expression = "java(toLong(value, 6))")
    @Mapping(target = "tipoInscricao", expression = "java(toInteger(value, 7))")
    @Mapping(target = "modalidade", expression = "java(toInteger(value, 8))")
    @Mapping(target = "statusCurso", expression = "java(toInteger(value, 9))")
    @Mapping(target = "descricao", expression = "java(fromClobToString(value, 10))")
    @Mapping(target = "prazoConclusao", expression = "java(toInteger(value, 11))")
    @Mapping(target = "idArquivo", expression = "java(toLong(value, 12))")
    @Mapping(target = "nomeConta", expression = "java(toString(value, 13))")
    @Mapping(target = "email", expression = "java(toString(value, 14))")
    @Mapping(target = "cpf", expression = "java(toString(value, 15))")
    @Mapping(target = "dataInicioTurma", expression = "java(toLocalDate(value, 16))")
    @Mapping(target = "dataFimTurma", expression = "java(toLocalDate(value, 17))")
    @Mapping(target = "progresso", expression = "java(toInteger(value, 18))")
    @Mapping(target = "avaliacao", expression = "java(toBigDecimal(value, 19))")
    @Mapping(target = "favoritado", expression = "java(toBooleanFromSimNao(value, 20))")
    @Mapping(target = "dataInscricao", expression = "java(toLocalDate(value, 21))")
    @Mapping(target = "vlNotaFinal", expression = "java(toBigDecimal(value, 22))")
    InscricaoItemListRespDto toMapItemList(Object value);

    @Mapping(target = "turma.nomeCurso", source = "turma.curso.tituloCurso")
    @Mapping(target = "turma.idCurso", source = "turma.curso.id")
    InscricaoCursoRespDto toDto(InscricaoCursoEntity entity);

    @IterableMapping(qualifiedByName = "toMapProgressoItemList")
    List<ItemProgressoDto> toMapProgressoItemList(List<Object> list);

    @Named("toMapProgressoItemList")
    @Mapping(target = "qtAvaliacaoPrevista", expression = "java(toInteger(value, 0))")
    @Mapping(target = "qtAulaPrevista", expression = "java(toInteger(value, 1))")
    @Mapping(target = "qtAvaliacaoRealizada", expression = "java(toInteger(value, 2))")
    @Mapping(target = "qtAulaRealizada", expression = "java(toInteger(value, 3))")
    ItemProgressoDto toMapProgressoItemList(Object value);

    //painel inscrições canceladas
    @IterableMapping(qualifiedByName = "toCanceladoItemList")
    List<CancelamentoRespDto> toCanceladoItemList(List<Object> list);

    @Named("toCanceladoItemList")
    @Mapping(target = "id", expression = "java(toLong(value, 0))")
    @Mapping(target = "tituloCurso", expression = "java(toString(value, 1))")
    @Mapping(target = "nome", expression = "java(toString(value, 2))")
    @Mapping(target = "cpf", expression = "java(toString(value, 3))")
    @Mapping(target = "dataInscricao", expression = "java(toLocalDate(value, 4))")
    @Mapping(target = "motivoCancelamento", expression = "java(toInteger(value, 5))")
    @Mapping(target = "dataCancelamento", expression = "java(toLocalDate(value, 6))")
    CancelamentoRespDto toCanceladoItemList(Object value);

    // alunos inscritos
    @IterableMapping(qualifiedByName = "toAlunoInscricaoItemList")
    List<AlunoInscricaoRespDto> toAlunoInscricaoItemList(List<Object[]> list);

    @Named("toAlunoInscricaoItemList")
    @Mapping(target = "idInscricaoCurso", expression = "java(toLong(value, 0))")
    @Mapping(target = "nomeCurso", expression = "java(toString(value, 1))")
    @Mapping(target = "nomeAluno", expression = "java(toString(value, 2))")
    @Mapping(target = "cpf", expression = "java(toString(value, 3))")
    @Mapping(target = "dtInscricao", expression = "java(toLocalDate(value, 4))")
    @Mapping(target = "status", expression = "java(mapStatusAndamentoCursoEnum(value, 5))")
    @Mapping(target = "progresso", expression = "java(toInteger(value, 6))")
    AlunoInscricaoRespDto toAlunoInscricaoItemList(Object value);

    // alunos com curso abandonado
    @IterableMapping(qualifiedByName = "toAlunoCursoAbandonadoItemList")
    List<AlunoInscricaoRespDto> toAlunoCursoAbandonadoItemList(List<Object[]> list);

    @Named("toAlunoCursoAbandonadoItemList")
    @Mapping(target = "idInscricaoCurso", expression = "java(toLong(value, 0))")
    @Mapping(target = "nomeCurso", expression = "java(toString(value, 1))")
    @Mapping(target = "nomeAluno", expression = "java(toString(value, 2))")
    @Mapping(target = "cpf", expression = "java(toString(value, 3))")
    @Mapping(target = "dtInscricao", expression = "java(toLocalDate(value, 4))")
    @Mapping(target = "dtRegistroAbandono", expression = "java(toLocalDate(value, 5))")
    AlunoInscricaoRespDto toAlunoCursoAbandonadoItemList(Object value);

    // alunos com curso concluído
    @IterableMapping(qualifiedByName = "toAlunoCursoConcluidoItemList")
    List<AlunoInscricaoRespDto> toAlunoCursoConcluidoItemList(List<Object[]> list);

    @Named("toAlunoCursoConcluidoItemList")
    @Mapping(target = "idInscricaoCurso", expression = "java(toLong(value, 0))")
    @Mapping(target = "nomeCurso", expression = "java(toString(value, 1))")
    @Mapping(target = "nomeAluno", expression = "java(toString(value, 2))")
    @Mapping(target = "cpf", expression = "java(toString(value, 3))")
    @Mapping(target = "dtInscricao", expression = "java(toLocalDate(value, 4))")
    @Mapping(target = "dtConclusao", expression = "java(toLocalDate(value, 5))")
    @Mapping(target = "valorNota", expression = "java(toBigDecimal(value, 6))")
    AlunoInscricaoRespDto toAlunoCursoConcluidoItemList(Object value);

    @Named("mapStatusAndamentoCursoEnum")
    default StatusAndamentoCursoEnum mapStatusAndamentoCursoEnum(Object codigo, Integer pos) {
        final Object obj = toObject(codigo, pos);
        return StatusAndamentoCursoEnum.forValue((Integer) obj);
    }
}
