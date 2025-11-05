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
public class PerguntaFrequenteDto {
    private Long idPerguntaFrequente;
    private String dsPergunta;
    private Boolean publicado = Boolean.FALSE;
    private Long nrOrdenacao;
    private String dsResposta;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;
}
