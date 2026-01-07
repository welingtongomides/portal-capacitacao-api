package br.gov.rj.pcapacitacao.model.dto.avaliacao;

import com.fasterxml.jackson.annotation.JsonView;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestaoRespDto {

    private Long id;
    private Long idAvaliacao;
    private String questao;
    private Boolean resposta;
    private Long valorNota;

}
