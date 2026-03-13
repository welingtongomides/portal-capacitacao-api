package br.gov.rj.pcapacitacao.model.dto.turma;

import java.time.LocalDate;

import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TurmaReqDto {

    private Long id;
    @NotNull
    private Long idCurso;
    @NotNull
    private LocalDate dataInicioTurma;
    private LocalDate dataFimTurma;
    @NotBlank
    private String local;
    @NotNull
    private Boolean indeterminado;
    @NotNull
    private Boolean ilimitada;
    @NotNull
    private StatusTurmaEnum statusInscricaoTurma;
    @NotNull
    private Integer quantidadeVagas;

}
