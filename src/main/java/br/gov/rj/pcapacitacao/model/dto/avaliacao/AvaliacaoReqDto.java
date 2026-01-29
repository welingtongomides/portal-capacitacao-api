package br.gov.rj.pcapacitacao.model.dto.avaliacao;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AvaliacaoReqDto {

    private Long id;

    @NotNull
    private Long idModulo;

    @NotBlank
    private String nome;

    @NotNull
    private Integer ordenacao;

    @NotNull
    private Integer numeroTentativas;

    @NotNull
    private Integer quantidadeTempoFinalizarAvaliacao;

    private Boolean publicado = false;

    private Boolean randomizarQuestoes = false;

    @NotEmpty
    private List<QuestaoReqDto> questoes;

}
