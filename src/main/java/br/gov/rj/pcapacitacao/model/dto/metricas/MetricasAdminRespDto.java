package br.gov.rj.pcapacitacao.model.dto.metricas;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetricasAdminRespDto {

    private Long qtdUsuariosCadastrados;
    private Long qtdAlunosAtivos;
    private Long qtdCursosCriados;
    private Long qtdCertificadosEmitidos;

}
