package br.gov.rj.pcapacitacao.model.dto.perguntafrequente;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PerguntaFrequenteRespDto {
    private Long idPerguntaFrequente;
    private String pergunta;
    private Boolean publicado = Boolean.FALSE;
    private Long ordem;
    private String resposta;
}
