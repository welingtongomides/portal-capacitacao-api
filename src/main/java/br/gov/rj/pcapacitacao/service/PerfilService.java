package br.gov.rj.pcapacitacao.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.perfil.FuncionalidadeDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PermissaoDto;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class PerfilService {
	private final PerfilKeycloakService perfilKeycloakService;
	private static final String PERMISSAO_ADMINISTRADOR= "default-roles-pcapacitacao-realm";
	
	public List<PerfilDto> listarPerfis() {
		List<PerfilDto> perfis = perfilKeycloakService.listarPerfis();
		if(perfis != null) {
			perfis.sort(Comparator.comparing(PerfilDto::getNome));
		}
		return perfis;
	}

	public List<PerfilDto> listarPerfis(String nome) {
		List<PerfilDto> perfis = listarPerfis();
		List<PerfilDto> perfisFiltrado = new ArrayList<PerfilDto>();
		if (perfis != null) {
			perfis.forEach(perfil -> {
				if (perfil.getNome().toUpperCase().contains(nome.toUpperCase())) {
					perfisFiltrado.add(perfil);
				}
			});
			
			perfisFiltrado.sort(Comparator.comparing(PerfilDto::getNome));
		}

		return perfisFiltrado;
	}

	public List<PermissaoDto> listarTodasPermissoes() {
		List<PermissaoDto> permissoes = perfilKeycloakService.listarTodasPermissoes();
		
		if(permissoes != null) {
			permissoes.removeIf(p -> p.getNome().equals(PERMISSAO_ADMINISTRADOR));
		}
		return permissoes;
	}
	
	public List<PermissaoDto> listarPermissoesPerfil(String perfilId) throws NegocioException {
		return perfilKeycloakService.listarPermissoesPerfil(perfilId); 
	}
	
	public List<FuncionalidadeDto> listarFuncionalidades() {
		return listarFuncionalidades(null);
	}
	
	public List<FuncionalidadeDto> listarFuncionalidadesPerfil(String perfilId) throws NegocioException{
		return listarFuncionalidades(listarPermissoesPerfil(perfilId));
	}
	
	private List<FuncionalidadeDto> listarFuncionalidades(List<PermissaoDto> permissoesPerfil) {
		List<FuncionalidadeDto> funcionalidades = new ArrayList<FuncionalidadeDto>();
		List<PermissaoDto> permissoes = listarTodasPermissoes();
		if (permissoes != null) {
			permissoes.forEach(permissao -> {
				FuncionalidadeDto funcionalidade = new FuncionalidadeDto();
				funcionalidade.setChave(obterChaveFuncionalidade(permissao));
				permissao.setSelecionando(false);
				
				if(permissoesPerfil !=  null) {
					permissao.setSelecionando(permissoesPerfil.contains(permissao));
				}

				if (funcionalidades.contains(funcionalidade)) {
					int index = funcionalidades.indexOf(funcionalidade);
					funcionalidade = funcionalidades.get(index);
					funcionalidade.getPermissoes().add(permissao);
				} else {
					funcionalidade.setPermissoes(new ArrayList<PermissaoDto>());
					funcionalidade.getPermissoes().add(permissao);
					funcionalidades.add(funcionalidade);
				}
			});
			
			funcionalidades.sort(Comparator.comparing(FuncionalidadeDto::getChave));
		}
		
		return funcionalidades;
	}
	
	
	public String criarPerfil(String nome) throws NegocioException {
		return perfilKeycloakService.criarPerfil(nome);
	}
	
	public void alterarPerfil(String perfilId, String novoNome) throws NegocioException {
		perfilKeycloakService.alterarPerfil(perfilId, novoNome);
	}

	public String consultarNomePerfil(String perfilId) throws NegocioException {
		return perfilKeycloakService.consultarNomePerfil(perfilId);
	}
	
	public void removerPerfil(String perfilId) throws NegocioException {
		perfilKeycloakService.removerPerfil(perfilId);
	}
	
	
	private String obterChaveFuncionalidade(PermissaoDto permissao) {
		return permissao.getNome().split("-")[1];
	}
}
