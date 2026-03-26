package br.gov.rj.pcapacitacao.model.dto.aula;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AulaLinksRespDto {
    private String nomeLink;
    private String urlLink;
}