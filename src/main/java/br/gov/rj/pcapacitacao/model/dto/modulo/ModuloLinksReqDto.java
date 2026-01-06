package br.gov.rj.pcapacitacao.model.dto.modulo;

import jakarta.validation.constraints.NotBlank;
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
    @NotBlank
    private String urlLink;
}
