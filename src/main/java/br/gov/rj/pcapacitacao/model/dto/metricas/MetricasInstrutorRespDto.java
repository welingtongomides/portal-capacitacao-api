package br.gov.rj.pcapacitacao.model.dto.metricas;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetricasInstrutorRespDto {

    private Long qtdAlunosAtivos;
    private Long qtdCursosEmAndamento;
    private Long qtdCursosConcluidos;
    private Long qtdCargaHorariaRealizada;

}
