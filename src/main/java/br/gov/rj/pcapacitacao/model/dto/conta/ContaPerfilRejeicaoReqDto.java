package br.gov.rj.pcapacitacao.model.dto.conta;

import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaPerfilRejeicaoReqDto implements Serializable{

	private static final long serialVersionUID = 1L;

	@NotBlank
	private String motivoRejeicao;

}
