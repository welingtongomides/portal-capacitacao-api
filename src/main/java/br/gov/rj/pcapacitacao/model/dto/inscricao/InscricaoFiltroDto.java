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
    private String nomeConta;
    private Long idConta;
    private Long idInstrutor;
    private Integer status;
    private Integer percentual;
    private Integer andamento;
    private String cpf;
    private String sortColumn;
    private String sortDirection;
    @NotNull
    private Integer pageSize;
    @NotNull
    private Integer pageNumber;
}
