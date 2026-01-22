package br.gov.rj.pcapacitacao.model.dto.inscricao;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CanceladoFiltroDto {
    private Long idConta;
    private Long idCurso;
    private LocalDate dtInicio;
    private LocalDate dtFim;
    private Integer motivo;
    private Integer ano;
    @NotNull
    private Integer pageSize;
    @NotNull
    private Integer pageNumber;
}
