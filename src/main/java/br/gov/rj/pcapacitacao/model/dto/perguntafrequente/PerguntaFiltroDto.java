package br.gov.rj.pcapacitacao.model.dto.perguntafrequente;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PerguntaFiltroDto {
    private String dsPergunta;
    private Boolean publicado;
    private Integer pageSize;
    private Integer pageNumber;
    private String sortColumn;
    private String sortDirection;
}
