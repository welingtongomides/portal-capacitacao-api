package br.gov.rj.pcapacitacao.model.dto.modulo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloLinksReqDto {
	private String nomeLink;
    private String urlLink;
}
