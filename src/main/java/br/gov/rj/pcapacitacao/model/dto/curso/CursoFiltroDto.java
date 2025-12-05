package br.gov.rj.pcapacitacao.model.dto.curso;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CursoFiltroDto {
    @NotNull
    private Integer pageNumber;
    @NotNull
    private Integer pageSize;
    private String titulo;
    private Integer status;
    private Integer modalidade;
    private Boolean publicado;
}
