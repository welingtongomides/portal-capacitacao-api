package br.gov.rj.pcapacitacao.model.dto.conta;

import java.io.Serializable;
import java.time.LocalDate;

import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaPerfilListDto implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long idConta;

	private Long idContaPerfil;
	
	private String nomeUsuario;

	private String emailUsuario;

	private String cpf;

	private String idKeyCloak;

	private String perfil;

	private Boolean habilitado;

	private LocalDate dataCadastro;

	private LocalDate dataAprovacao;
	
	private LocalDate dataReprovacao;
	
	private TipoStatusPerfilEnum status;
	
	public Boolean getPodeAprovar() {
		if (status.getCodigo().equals(TipoStatusPerfilEnum.PENDENTE.getCodigo())
				|| status.getCodigo().equals(TipoStatusPerfilEnum.REPROVADO.getCodigo())) {
			return true;
		}
		return false;
	}

	public Boolean getPodeReprovar() {
		if (status.getCodigo().equals(TipoStatusPerfilEnum.PENDENTE.getCodigo())
				|| status.getCodigo().equals(TipoStatusPerfilEnum.APROVADO.getCodigo())) {
			return true;
		}
		return false;
	}
	
	public Boolean getPodeHabilitar() {
		if (status.getCodigo().equals(TipoStatusPerfilEnum.APROVADO.getCodigo())) {
			return true;
		}
		return false;
	}
}
