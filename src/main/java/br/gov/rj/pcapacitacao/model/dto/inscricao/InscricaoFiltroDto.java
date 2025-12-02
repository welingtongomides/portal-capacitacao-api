package br.gov.rj.pcapacitacao.model.dto.inscricao;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InscricaoFiltroDto {
    private String nomeCurso;
    private Long idConta;
    @NotNull
    private Integer pageSize;
    @NotNull
    private Integer pageNumber;
    private String sortColumn;
    private String sortDirection;
}
