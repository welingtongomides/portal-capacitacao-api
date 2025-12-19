package br.gov.rj.pcapacitacao.model.dto.avaliacao;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AvaliacaoRespDto {

    private Long id;
    private Long idModulo;
    private String nome;
    private Integer numeroTentativas;
    private Integer quantidadeTempoFinalizarAvaliacao;
    private Boolean publicado = false;
    private Boolean randomizarQuestoes = false;
    private List<QuestaoRespDto> questoes;

}
