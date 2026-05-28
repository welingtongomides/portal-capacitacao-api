package br.gov.rj.pcapacitacao.model.dto.paginaaula;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO enxuto usado pela grid de páginas da aula no cadastro.
 * Carrega apenas os campos necessários (sem blocos/arquivos) por meio de query nativa.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginaAulaListaDto {

    private Long id;
    private Long idAula;
    private String titulo;
    private Integer ordenacao;
    private Boolean publicado;
    private Boolean apresentarNoMenu;
}
