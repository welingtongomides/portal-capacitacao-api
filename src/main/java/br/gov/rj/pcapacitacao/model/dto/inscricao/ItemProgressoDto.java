package br.gov.rj.pcapacitacao.model.dto.inscricao;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ItemProgressoDto {
    private Integer qtAvaliacaoPrevista;
    private Integer qtAvaliacaoRealizada;
    private Integer qtAulaPrevista;
    private Integer qtAulaRealizada;
}
