package br.gov.rj.pcapacitacao.model.dto.conta;

import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PerfilVinculoReqDto implements Serializable {

	private static final long serialVersionUID = 1L;

	@NotBlank
	private String idPerfil;
	
	@NotNull
	private Long idConta;
}
