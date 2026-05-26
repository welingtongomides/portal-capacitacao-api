package br.gov.rj.pcapacitacao.model.dto.inscricao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import br.gov.rj.pcapacitacao.model.dto.conta.ContaRespDto;
import br.gov.rj.pcapacitacao.model.dto.turma.TurmaRespDto;
import br.gov.rj.pcapacitacao.model.enums.MotivoCancelamentoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusInscricaoCursoEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InscricaoCursoRespDto {
    private Long id;
    private ContaRespDto conta;
    private LocalDateTime dataInscricao;
    private LocalDateTime dataAtualizacao;
    private LocalDateTime dtCancelamento;
    private TurmaRespDto turma;
    private StatusInscricaoCursoEnum statusInscricao;
    private StatusAndamentoCursoEnum statusAndamento;
    private MotivoCancelamentoEnum motivoCancelamento;
    private LocalDateTime dataInicio;
    private LocalDateTime dataRegistroAbandono;
    private Long idUltimoAndamento;
    private BigDecimal valorNotaFinal;
    private String numeroControle;
}
