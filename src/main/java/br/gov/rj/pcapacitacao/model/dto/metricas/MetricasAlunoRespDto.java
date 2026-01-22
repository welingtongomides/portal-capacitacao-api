package br.gov.rj.pcapacitacao.model.dto.metricas;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetricasAlunoRespDto {

    private Integer qtdInscricoesRealizadas;
    private Integer qtdCursosEmAndamento;
    private Integer qtdCursosConcluidos;
    private Integer qtdCargaHorariaRealizada;

}
