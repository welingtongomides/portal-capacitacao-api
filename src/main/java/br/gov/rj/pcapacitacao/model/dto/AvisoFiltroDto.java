package br.gov.rj.pcapacitacao.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AvisoFiltroDto {
    private String dsTitulo;
    private String flPublicado;
    private Integer pageSize;
    private Integer pageNumber;
    private String sortColumn;
    private String sortDirection;
}
