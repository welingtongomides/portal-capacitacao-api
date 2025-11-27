package br.gov.rj.pcapacitacao.model.dto.modulo;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ModuloLinksRespDto {
    private String nomeLink;
    private String urlLink;
}