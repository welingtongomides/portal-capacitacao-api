package br.gov.rj.pcapacitacao.model.dto.curso;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TipologiaCursoRespDto {
    private Long id;
    private String titulo;
    private String descricao;
}
