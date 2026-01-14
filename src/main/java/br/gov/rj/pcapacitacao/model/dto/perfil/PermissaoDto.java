package br.gov.rj.pcapacitacao.model.dto.perfil;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class PermissaoDto {
	@EqualsAndHashCode.Include
	private String id;
	private String nome;
	private String descricao;
	private Boolean selecionando;

}