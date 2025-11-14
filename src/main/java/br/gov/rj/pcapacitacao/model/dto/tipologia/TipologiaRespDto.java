package br.gov.rj.pcapacitacao.model.dto.tipologia;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TipologiaRespDto {
    private Long id;
    private String titulo;
    private String descricao;
    private String cursos;
    private Boolean publicado;
    private Long ordenacao;
}
