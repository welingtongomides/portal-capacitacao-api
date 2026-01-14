package br.gov.rj.pcapacitacao.model.dto.inscricao;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RegistrarAvaliacaoQuestaoRespDto {

    @NotNull
    private Long idQuestao;

    @NotNull
    private Boolean acertou;
}
