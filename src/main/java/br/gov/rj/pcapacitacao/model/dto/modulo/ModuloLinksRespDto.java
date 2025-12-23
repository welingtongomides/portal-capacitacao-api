package br.gov.rj.pcapacitacao.model.dto.modulo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ModuloLinksRespDto {
    private String nomeLink;
    private String urlLink;
}