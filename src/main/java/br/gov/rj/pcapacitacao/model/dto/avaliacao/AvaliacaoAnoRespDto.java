package br.gov.rj.pcapacitacao.model.dto.avaliacao;

import java.util.List;

import br.gov.rj.pcapacitacao.model.dto.inscricao.AvaliacaoAnoItemDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AvaliacaoAnoRespDto {
    private List<AvaliacaoAnoItemDto> avaliacoes;
    private Integer totalComentario;

}
