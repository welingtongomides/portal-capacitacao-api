package br.gov.rj.pcapacitacao.model.dto.inscricao;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AvaliacaoCursoRespDto {
    private Long idAvaliacao;
    private Long idAvaliacaoCurso;
    private String nome;
    private BigDecimal valorNota;
    private Integer quantTentativas;
    private Integer quantTempoFinalizar;
}
