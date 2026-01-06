package br.gov.rj.pcapacitacao.model.dto.avaliacao;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AvaliacaoRespDto {

    private Long id;
    private Long idModulo;
    private String nome;
    private Integer ordenacao;
    private Integer numeroTentativas;
    private Integer quantidadeTempoFinalizarAvaliacao;
    private Boolean publicado = false;
    private Boolean randomizarQuestoes = false;
    private List<QuestaoRespDto> questoes;

}
