package br.gov.rj.pcapacitacao.model.dto.turma;

import java.time.LocalDate;

import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TurmaRespDto {
	
	private Long idTurma;
    private LocalDate dataInicioTurma;
    private LocalDate dataFimTurma;
    private String local;
    private Boolean indeterminado;
    private Boolean ilimitada;
    private StatusTurmaEnum statusInscricaoTurma;
    private String nomeCurso;
    private Long idCurso;
    private Integer quantidadeVagas;

}
