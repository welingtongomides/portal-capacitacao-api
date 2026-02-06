package br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem;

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
public class TrilhaAprendizagemFiltroDto {
    private String titulo;
    private String descricao;
    private String publicado;
    private Integer cargaHoraria;
    private String maximo;
    private String curso;
    @NotNull
    private Integer pageSize;
    @NotNull
    private Integer pageNumber;
    private String sortColumn;
    private String sortDirection;
}
