package br.gov.rj.pcapacitacao.model.dto.perfil;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class FuncionalidadeDto {
	@EqualsAndHashCode.Include
	private String chave;
	private String nome;

	private List<PermissaoDto> permissoes;
}