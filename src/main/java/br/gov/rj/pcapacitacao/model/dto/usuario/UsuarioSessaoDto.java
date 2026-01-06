package br.gov.rj.pcapacitacao.model.dto.usuario;

import java.util.List;
import java.util.Objects;

import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UsuarioSessaoDto {

	private String idKeycloak;
	private String cpf;
	private String nome;
	private String nomeCompleto;
	private String email;
	private PerfilDto ultimoPerfilLogado;
	private Boolean temPefilAssociado;
	private Long idConta;
	private List<String> permissoes;
	private List<PerfilDto> perfis;

	public UsuarioSessaoDto(String idKeycloak, String cpf,String nome, String nomeCompleto,  String email, List<String> permissoes) {
		this.idKeycloak = idKeycloak;
		this.cpf = cpf;
		this.nome = nome;
		this.nomeCompleto = nomeCompleto;
		this.email = email;
		this.permissoes = permissoes;
	}

	public Boolean isServidorGesperg() {
		// Implementar a regra
		return true;
	}

	public Boolean isAdministrador() {
		if (Objects.nonNull(perfis)) {
			return perfis.stream().filter((p -> p.getNome().toUpperCase().equals(PerfilDto.PERFIL_ADMINISTRADOR)))
					.count() > 0;
		}
		return false;
	}

	public Boolean isAluno() {
		if (Objects.nonNull(perfis)) {
			return perfis.stream().filter((p -> p.getNome().toUpperCase().equals(PerfilDto.PERFIL_ALUNO))).count() > 0;
		}
		return false;
	}

	public Boolean isInstrutor() {
		if (Objects.nonNull(perfis)) {
			return perfis.stream().filter((p -> p.getNome().toUpperCase().equals(PerfilDto.PERFIL_INSTRUTOR)))
					.count() > 0;
		}
		return false;
	}
}
