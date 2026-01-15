package br.gov.rj.pcapacitacao.model.dto.inscricao;

import java.math.BigDecimal;
import java.time.LocalDate;

import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProgressoCursoRespDto {
    private Long id;
    private Double percentProgresso;
    private Integer quantAvaliacaoRealizada;
    private StatusAndamentoCursoEnum statusCurso;
    private LocalDate dataInscricao;
    private LocalDate dataTerminoCurso;
    private Integer qtAvaliacaoPrevista;
    private Integer qtAvaliacaoRealizada;
    private BigDecimal notaFinal;
    private Boolean respondeuAvaliacao;

}
