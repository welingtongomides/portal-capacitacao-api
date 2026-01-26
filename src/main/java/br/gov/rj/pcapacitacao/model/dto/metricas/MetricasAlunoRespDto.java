package br.gov.rj.pcapacitacao.model.dto.metricas;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetricasAlunoRespDto {

    private Long qtdInscricoesRealizadas;
    private Long qtdCursosEmAndamento;
    private Long qtdCursosConcluidos;
    private Long qtdCargaHorariaRealizada;

}
