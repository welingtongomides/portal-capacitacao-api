package br.gov.rj.pcapacitacao.model.dto.avaliacao;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestaoSemRespostaRespDto {

    private Long id;
    private String questao;
    private Long valorNota;

}
