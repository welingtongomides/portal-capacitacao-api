package br.gov.rj.pcapacitacao.model.dto.inscricao;

import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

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
}
