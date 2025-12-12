package br.gov.rj.pcapacitacao.model.dto.curso;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CursoFiltro {

    private Integer pageNumber;
    private Integer pageSize;
    private String titulo;
    private Integer status;
    private Integer modalidade;
    private Boolean publicado;
}
