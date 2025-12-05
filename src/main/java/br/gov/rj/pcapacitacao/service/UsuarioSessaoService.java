package br.gov.rj.pcapacitacao.service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.usuario.PerfilDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.repository.ContaRepository;

@Service
public class UsuarioSessaoService {

	@Autowired
	private ContaRepository contaRepository;

	@Autowired
	private PerfilKeycloakService perfilKeycloakService;

	public UsuarioSessaoDto obterUsuarioLogado() throws ApplicationException {

		UsuarioSessaoDto usuario = obterDadosToken();

		if (Objects.nonNull(usuario.getCpf())) {

			Optional<ContaEntity> conta = contaRepository.findByCpf(usuario.getCpf());

			if (conta.isPresent()) {
				usuario.setIdConta(conta.get().getId());
			}

		}
		
		List<PerfilDto> perfis = perfilKeycloakService.listarPerfisDoUsuario(usuario.getIdKeycloak());
		usuario.setPerfis(perfis);

		return usuario;
	}

	private UsuarioSessaoDto obterDadosToken() throws ApplicationException {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication == null || !authentication.isAuthenticated()) {
			throw new ApplicationException("Usuário não autenticado.");
		}

		if (authentication.getPrincipal() instanceof Jwt jwt) {

			String id = jwt.getSubject();
			String nome = jwt.getClaimAsString("name");
			String email = jwt.getClaimAsString("email");

			String cpf = jwt.getClaimAsString("preferred_username");

			List<String> permissoes = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority)
					.toList();

			return new UsuarioSessaoDto(id, cpf, nome, email, permissoes);
		}

		String username = authentication.getName();

		List<String> permissoes = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();

		return new UsuarioSessaoDto(null, null, username, null,

				permissoes);
	}
}
