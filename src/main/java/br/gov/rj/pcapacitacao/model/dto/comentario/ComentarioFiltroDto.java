package br.gov.rj.pcapacitacao.model.dto.comentario;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ComentarioFiltroDto {
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private Integer valorNota;
    private Long idInstrutor;
    @NotNull
    private Integer pageSize;
    @NotNull
    private Integer pageNumber;
}
