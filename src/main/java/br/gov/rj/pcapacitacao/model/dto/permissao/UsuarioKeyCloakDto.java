package br.gov.rj.pcapacitacao.model.dto.permissao;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UsuarioKeyCloakDto {
	private String id;
	private String username;
	private String nome;
	private String email;
	private String perfil;
	private String senha;
	private Boolean habilitado;
}
