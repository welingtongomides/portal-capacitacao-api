package br.gov.rj.pcapacitacao.model.dto.conta;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaPerfilRejeicaoReqDto {

	@NotBlank
	private String motivoRejeicao;

}
