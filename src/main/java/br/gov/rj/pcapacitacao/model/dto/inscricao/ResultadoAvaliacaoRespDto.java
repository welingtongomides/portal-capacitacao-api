package br.gov.rj.pcapacitacao.model.dto.inscricao;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ResultadoAvaliacaoRespDto {
    private Long idInscricao;
    private Long idAvaliacao;
    private LocalDateTime dataAvaliacao;
    private Integer tentativasRealizadas;
    private BigDecimal notaCalculada;
}
