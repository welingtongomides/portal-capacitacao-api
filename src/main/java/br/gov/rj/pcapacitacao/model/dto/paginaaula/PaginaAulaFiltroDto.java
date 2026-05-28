package br.gov.rj.pcapacitacao.model.dto.paginaaula;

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
public class PaginaAulaFiltroDto {

    private Integer pageNumber;
    private Integer pageSize;
    private Long idAula;
    private String titulo;
    private String descricao;
    private Boolean publicado;
}
