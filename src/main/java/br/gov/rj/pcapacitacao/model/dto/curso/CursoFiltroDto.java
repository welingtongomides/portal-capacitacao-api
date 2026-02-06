package br.gov.rj.pcapacitacao.model.dto.curso;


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
