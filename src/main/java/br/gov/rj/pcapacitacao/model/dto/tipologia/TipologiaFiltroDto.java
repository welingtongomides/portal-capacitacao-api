package br.gov.rj.pcapacitacao.model.dto.tipologia;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
public class TipologiaFiltroDto {
    private String titulo;
    private String publicado;
    @NotNull
    private Integer pageSize;
    @NotNull
    private Integer pageNumber;
    private String sortColumn;
    private String sortDirection;
}
