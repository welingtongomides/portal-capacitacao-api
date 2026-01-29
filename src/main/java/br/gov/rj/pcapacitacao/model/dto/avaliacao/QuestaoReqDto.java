package br.gov.rj.pcapacitacao.model.dto.avaliacao;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestaoReqDto {

    private Long id;

    @NotBlank
    private String questao;

    @NotNull
    private Boolean resposta;

    @NotNull
    private Long valorNota;

}
