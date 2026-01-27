package br.gov.rj.pcapacitacao.model.dto.perfil;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PerfilFiltroDto {

	@NotNull
	private Integer pageSize;

	@NotNull
	private Integer pageNumber;

	private String nome;

}