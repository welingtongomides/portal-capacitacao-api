package br.gov.rj.pcapacitacao.model.dto.perguntafrequente;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PerguntaFrequenteReqDto {
    private Long id;
    @NotBlank
    private String pergunta;
    @NotBlank
    private String resposta;
    @NotNull
    private Boolean publicado;
    @NotNull
    private Long ordem;
}
