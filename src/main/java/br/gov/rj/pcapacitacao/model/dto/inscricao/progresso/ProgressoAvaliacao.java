package br.gov.rj.pcapacitacao.model.dto.inscricao.progresso;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProgressoAvaliacao {

    private Long idAvaliacao;
    private String tituloAvaliacao;
    private Integer tempo;
    private Integer numeroTentativas;
}
