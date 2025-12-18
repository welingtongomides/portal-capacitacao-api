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
public class QuestaoRespDto {

    private Long id;
    private Long idAvaliacao;
    private String titulo;
    private String questao;
    private Boolean resposta;
    private Long valorNota;

}
