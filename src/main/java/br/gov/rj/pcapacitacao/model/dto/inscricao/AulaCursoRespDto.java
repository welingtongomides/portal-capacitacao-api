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
public class AulaCursoRespDto {
    private Long idAula;
    private Long idAndamentoCurso;
    private String titulo;
}
//br.gov.rj.pcapacitacao.model.dto.inscricao.AulaCursoRespDto