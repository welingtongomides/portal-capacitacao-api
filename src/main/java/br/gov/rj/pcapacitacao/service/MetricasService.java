package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.model.dto.metricas.MetricasAdminRespDto;
import br.gov.rj.pcapacitacao.model.dto.metricas.MetricasAlunoRespDto;
import br.gov.rj.pcapacitacao.model.dto.metricas.MetricasInstrutorRespDto;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusInscricaoCursoEnum;
import br.gov.rj.pcapacitacao.model.mapper.AulaConteudoMapper;
import br.gov.rj.pcapacitacao.model.mapper.AulaMapper;
import br.gov.rj.pcapacitacao.repository.AulaConteudoRepository;
import br.gov.rj.pcapacitacao.repository.AulaRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Data
public class MetricasService {

    private static final Logger logger = LoggerFactory.getLogger(MetricasService.class);

    private final InscricaoCursoRepository inscricaoCursoRepository;

    public MetricasAlunoRespDto obterMetricasAluno(Long idContaAluno) {

        Long qtdInscricoesRealizadas_metricaAluno = inscricaoCursoRepository.qtdInscricoesRealizadas_metricaAluno(
                idContaAluno);

        Long qtdCursosEmAndamento_metricaAluno = inscricaoCursoRepository.qtdCursosEmAndamento_metricaAluno(
                StatusAndamentoCursoEnum.EMANDAMENTO.getCodigo(),
                idContaAluno);

        Long qtdCursosConcluidos_metricaAluno = inscricaoCursoRepository.qtdCursosConcluidos_metricaAluno(
                StatusAndamentoCursoEnum.CONCLUIDO.getCodigo(),
                idContaAluno);

        Long qtdCargaHorariaRealizada_metricaAluno = inscricaoCursoRepository.qtdCargaHorariaRealizada_metricaAluno(
                StatusInscricaoCursoEnum.APROVADA.getCodigo(),
                StatusAndamentoCursoEnum.CONCLUIDO.getCodigo(),
                idContaAluno);

        return MetricasAlunoRespDto.builder()
                .qtdInscricoesRealizadas(qtdInscricoesRealizadas_metricaAluno == null ? 0 : qtdInscricoesRealizadas_metricaAluno)
                .qtdCursosEmAndamento(qtdCursosEmAndamento_metricaAluno == null ? 0 : qtdCursosEmAndamento_metricaAluno)
                .qtdCursosConcluidos(qtdCursosConcluidos_metricaAluno == null ? 0 : qtdCursosConcluidos_metricaAluno)
                .qtdCargaHorariaRealizada(qtdCargaHorariaRealizada_metricaAluno == null ? 0 : qtdCargaHorariaRealizada_metricaAluno)
                .build();
    }

    public MetricasInstrutorRespDto obterMetricasInstrutor() {

        Long qtdAlunosAtivos_metricaInstrutor =
                inscricaoCursoRepository.qtdAlunosAtivos_metricaInstrutor();

        Long qtdCursosEmAndamento_metricaInstrutor =
                inscricaoCursoRepository.qtdCursosEmAndamento_metricaInstrutor(
                        StatusAndamentoCursoEnum.EMANDAMENTO.getCodigo());

        Long qtdCursosConcluidos_metricaInstrutor =
                inscricaoCursoRepository.qtdCursosConcluidos_metricaInstrutor(
                        StatusAndamentoCursoEnum.CONCLUIDO.getCodigo());

        Long qtdCargaHorariaRealizada_metricaInstrutor =
                inscricaoCursoRepository.qtdCargaHorariaRealizada_metricaInstrutor(
                        StatusInscricaoCursoEnum.APROVADA.getCodigo(),
                        StatusAndamentoCursoEnum.CONCLUIDO.getCodigo());

        return MetricasInstrutorRespDto.builder()
                .qtdAlunosAtivos(qtdAlunosAtivos_metricaInstrutor)
                .qtdCursosEmAndamento(qtdCursosEmAndamento_metricaInstrutor)
                .qtdCursosConcluidos(qtdCursosConcluidos_metricaInstrutor)
                .qtdCargaHorariaRealizada(qtdCargaHorariaRealizada_metricaInstrutor)
                .build();

    }

    public MetricasAdminRespDto obterMetricasAdmin() {

        Long qtdUsuariosCadastrados_metricasAdm =   inscricaoCursoRepository.qtdUsuariosCadastrados_metricasAdm();
        Long qtdAlunosAtivos_metricasAdm =          inscricaoCursoRepository.qtdAlunosAtivos_metricasAdm();
        Long qtdCursosCriados_metricasAdm =         inscricaoCursoRepository.qtdCursosCriados_metricasAdm();

        //TODO: a consulta de certificados ainda não foi feita pois a tabela ainda está sendo criada
        Long qtdCertificadosEmitidos_metricasAdm =  inscricaoCursoRepository.qtdCertificadosEmitidos_metricasAdm();

        return MetricasAdminRespDto.builder()
                .qtdUsuariosCadastrados(qtdUsuariosCadastrados_metricasAdm)
                .qtdAlunosAtivos(qtdAlunosAtivos_metricasAdm)
                .qtdCursosCriados(qtdCursosCriados_metricasAdm)
                .qtdCertificadosEmitidos(qtdCertificadosEmitidos_metricasAdm)
                .build();
    }
}
