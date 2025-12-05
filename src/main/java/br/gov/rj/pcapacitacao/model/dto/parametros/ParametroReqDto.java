package br.gov.rj.pcapacitacao.model.dto.parametros;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParametroReqDto {
	
	@NotBlank
	private String sigla;
	private String valor;
	
}
