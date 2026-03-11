package br.gov.rj.pcapacitacao.model.dto.inscricao.progresso;

import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AlunoInscricaoRespDto {
    private Long idConta;
    private Long idCurso;
    private Long idInscricaoCurso;
    private LocalDate dtInscricao;
    private LocalDate dtCancelamento;
    private LocalDate dtConclusao;
    private String nomeAluno;
    private String nomeCurso;
    private String cpf;
    private StatusAndamentoCursoEnum status;
    private BigDecimal valorNota;
}
