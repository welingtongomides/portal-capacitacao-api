package br.gov.rj.pcapacitacao.model.dto.inscricao.progresso;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProgressoAvaliacao {

    private Long idAvaliacao;
    private String tituloAvaliacao;
    private Integer tempo;
    private Integer numeroTentativas;

    private Boolean aprovado;
    private BigDecimal notaCalculada;
}
