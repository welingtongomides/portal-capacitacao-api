package br.gov.rj.pcapacitacao.model.dto.conta;

import java.io.Serializable;

import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaPerfilListDto implements Serializable{
	private static final long serialVersionUID = 1L;

	private Long idConta;
	
	private String nomeUsuario;

	private String emailUsuario;

	private String cpf;
	
	private String idContaPerfil;
	
	private String idKeyCloak;
	
	private String perfil;
	
	private Boolean habilitado;
	
	private TipoStatusPerfilEnum status;

	
}
