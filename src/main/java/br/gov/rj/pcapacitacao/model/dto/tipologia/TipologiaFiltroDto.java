package br.gov.rj.pcapacitacao.model.dto.tipologia;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TipologiaFiltroDto {
    private String titulo;
    private Boolean publicado;
    private Integer pageSize;
    private Integer pageNumber;
    private String sortColumn;
    private String sortDirection;
}
