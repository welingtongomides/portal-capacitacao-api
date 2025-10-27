package br.gov.rj.pcapacitacao.model.dto;

import java.time.LocalDate;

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
    private Integer statusInscricaoTurma;

}
