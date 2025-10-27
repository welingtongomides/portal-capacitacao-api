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
public class TurmaReqDto {

    private Long idTurma;
    private Long idCurso;
    private LocalDate dataInicioTurma;
    private LocalDate dataFimTurma;
    private String local;
    private Boolean indeterminado;
    private Integer statusInscricaoTurma;
}
