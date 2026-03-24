package br.gov.rj.pcapacitacao.model.dto.comentario;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ComentarioFiltroDto {
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private Integer valorNota;
    private Long idInstrutor;
    private Long idIdCurso;
    @NotNull
    private Integer pageSize;
    @NotNull
    private Integer pageNumber;
}
