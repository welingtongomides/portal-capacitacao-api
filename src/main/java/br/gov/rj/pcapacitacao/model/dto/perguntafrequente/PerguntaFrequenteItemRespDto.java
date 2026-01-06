package br.gov.rj.pcapacitacao.model.dto.perguntafrequente;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PerguntaFrequenteItemRespDto {
    private Long id;
    private String pergunta;
    private String resposta;
}
