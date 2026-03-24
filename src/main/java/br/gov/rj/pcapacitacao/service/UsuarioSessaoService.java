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

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PermissaoDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioFilterDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioRespDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.PerfilLogadoEntity;
import br.gov.rj.pcapacitacao.model.mapper.ContaMapper;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import br.gov.rj.pcapacitacao.repository.PerfilLogadoRepository;

@Service
public class UsuarioSessaoService {

	@Autowired
	private ContaRepository contaRepository;
	@Autowired
	private PerfilKeycloakService perfilKeycloakService;

	@Autowired
	private PerfilLogadoRepository perfilLogadoRepository;

	@Autowired
	ContaMapper mapper;

	public UsuarioSessaoDto obterUsuario() throws ApplicationException {
		UsuarioSessaoDto usuario = obterDadosToken();
		if (Objects.nonNull(usuario.getCpf())) {
			Optional<ContaEntity> conta = contaRepository.findByCpf(usuario.getCpf());
			if (conta.isPresent()) {
				usuario.setIdConta(conta.get().getId());

			}
		}

		if (usuario.getIdKeycloak() != null) {
			usuario.setPerfis(perfilKeycloakService.listarPerfisDoUsuario(usuario.getIdKeycloak()));
		}

		if (usuario.getPerfis() == null || usuario.getPerfis().isEmpty()) {
			usuario.setTemPefilAssociado(false);
		} else {
			usuario.setTemPefilAssociado(true);

			Optional<PerfilLogadoEntity> perfil = perfilLogadoRepository.findById(usuario.getIdConta());
			if (perfil.isPresent()) {

				Optional<PerfilDto> perfilSelecionado = usuario.getPerfis().stream()
						.filter(p -> p.getId().equals(perfil.get().getIdPefil())).findFirst();

				if (perfilSelecionado.isPresent()) {
					usuario.setUltimoPerfilLogado(
							new PerfilDto(perfilSelecionado.get().getId(), perfilSelecionado.get().getNome()));
				} else {
					usuario.setUltimoPerfilLogado(usuario.getPerfis().get(0));
				}

			} else {
				usuario.setUltimoPerfilLogado(usuario.getPerfis().get(0));
			}

		}

		if (Objects.nonNull(usuario.getUltimoPerfilLogado())) {
			usuario.setPermissoes(perfilKeycloakService.listarPermissoesPerfil(usuario.getUltimoPerfilLogado().getId())
					.stream().map(PermissaoDto::getNome).toList());
		}

		return usuario;
	}

	private UsuarioSessaoDto obterDadosToken() throws ApplicationException {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication == null || !authentication.isAuthenticated()) {
			// Lançar exception
		}

		if (authentication.getPrincipal() instanceof Jwt jwt) {
			String id = jwt.getSubject();
			String nome = jwt.getClaimAsString("name");
			String email = jwt.getClaimAsString("email");
			String cpf = jwt.getClaimAsString("preferred_username");
			return new UsuarioSessaoDto(id, cpf, nome.trim().split("\\s+")[0], nome, email, null);
		}
		return new UsuarioSessaoDto(null, null, authentication.getName(), authentication.getName(), null,
				authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList());
	}

	public List<UsuarioRespDto> pesquisar(UsuarioFilterDto filtro) throws ApplicationException {
		DynamicParameters parameters = DynamicParameters.get();
		String nome = filtro.getNome() == null ? null : filtro.getNome().toUpperCase();

		parameters.appendLike("nome", nome);
		parameters.append("cpf", filtro.getCpf());

		List<UsuarioRespDto> itens = mapper.toMapContaItemList(contaRepository.findNative("usuario-list", parameters));

		return itens;
	}
}
