package br.gov.rj.pcapacitacao.model.dto.modulo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloLinksReqDto {

	@Size(max = 500, message = "O nome do link deve ter no máximo 500 caracteres")
	private String nomeLink;
    @NotBlank
    @Size(max = 4000, message = "A URL do link deve ter no máximo 4000 caracteres")
    private String urlLink;
}
