package br.gov.rj.pcapacitacao.model.dto.tipologia;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TipologiaItemRespDto {
    private Long id;
    private String titulo;
    private Boolean publicado;
    private Long ordenacao;
}
