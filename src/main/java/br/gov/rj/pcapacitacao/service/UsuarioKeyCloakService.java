package br.gov.rj.pcapacitacao.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.config.props.KeycloakProperties;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.conta.TrocaSenhaReqDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioKeyCloakDto;
import jakarta.ws.rs.core.Response;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Data
@Slf4j
public class UsuarioKeyCloakService {

	private static final String SENHA_DEFAULT = "Portal123@";
	public static final String PERFIL_ADMINISTRADOR = "adminstrador";
	public static final String PERFIL_ALUNO = "aluno";
	public static final String PERFIL_INSTRUTOR = "instrutor";

	@Autowired
	private final Keycloak keycloak;

	@Autowired
	private final KeycloakProperties props;

	public String incluir(UsuarioKeyCloakDto body) throws NegocioException {

		String userId = null;

		if (body.getId() != null) {
			throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
		}

		List<UserRepresentation> usersSearch = keycloak.realm(props.getRealm()).users().search(body.getUsername());

		if (usersSearch != null && !usersSearch.isEmpty()) {
			throw new NegocioException(MessageKeyEnum.MSG055);// Usuario já cadastrado
		}

		try {

			CredentialRepresentation credential = new CredentialRepresentation();
			credential.setType(CredentialRepresentation.PASSWORD);
			credential.setValue(body.getSenha());
			credential.setTemporary(false);
			UserRepresentation user = new UserRepresentation();
			user.singleAttribute("locale", "pt-BR");
			user.setUsername(body.getUsername());
			user.setEmail(body.getEmail());
			convertCampoNome(body, user);
			user.setEnabled(false);
			user.setCredentials(Arrays.asList(credential));

			Response response = keycloak.realm(props.getRealm()).users().create(user);
			final int status = response.getStatus();

			if (status == HttpStatus.CREATED.value()) {

				userId = CreatedResponseUtil.getCreatedId(response);

			} else {
				throw new NegocioException(MessageKeyEnum.MSG030);
			}
		} catch (Exception e) {
			log.error("Erro na inclusão do UsuarioKeyCloak", e);
			throw new NegocioException(MessageKeyEnum.MSG030);
		}

		return userId;
	}

	public Boolean atualizar(UsuarioKeyCloakDto body) throws NegocioException {
		if (body.getId() == null) {
			throw new NegocioException(MessageKeyEnum.ID_INVALIDO); // Id não informado
		}
		try {
			CredentialRepresentation credential = null;
			if (body.getSenha() != null) {
				credential = new CredentialRepresentation();
				credential.setType(CredentialRepresentation.PASSWORD);
				credential.setValue(body.getSenha());
				credential.setTemporary(false);
			}
			UserResource userResource = keycloak.realm(props.getRealm()).users().get(body.getId());

			UserRepresentation user = userResource.toRepresentation();
			if (body.getSenha() != null) {
				user.setCredentials(Arrays.asList(credential));
			}
			if (!user.getUsername().equals(body.getUsername())) {
				throw new NegocioException(MessageKeyEnum.MSG055);
			}

			convertCampoNome(body, user);

			user.setEmail(body.getEmail());

			userResource.update(user);

		} catch (Exception e) {
			log.error("Erro na atualização do UsuarioKeyCloak", e);
			throw new NegocioException(MessageKeyEnum.MSG031);
		}
		return true;

	}

	public void habilitar(String id, Boolean habilitado) throws NegocioException {

		UserResource userResource = keycloak.realm(props.getRealm()).users().get(id);

		UserRepresentation user = userResource.toRepresentation();

		user.setEnabled(habilitado);

		userResource.update(user);

	}

	public PageableRespDto<UsuarioKeyCloakDto> pesquisar(Integer pageNumber, Integer pageSize, String usuario) {

		List<UsuarioKeyCloakDto> usuarios = new ArrayList<>();

		RealmResource realmResource = keycloak.realm(props.getRealm());
		UsersResource usersResource = realmResource.users();

		usersResource.list(0, 1000).stream().forEach((u) -> {

			UserResource user = usersResource.get(u.getId());

			if (filtroPesquisa(usuario, u) && !isAdmUser(u)) {
				var usuarioDto = convertUsusario(u, user.roles().getAll().getRealmMappings());
				usuarios.add(usuarioDto);
			}

		});

		Collections.sort(usuarios, new Comparator<UsuarioKeyCloakDto>() {

			@Override
			public int compare(UsuarioKeyCloakDto u, UsuarioKeyCloakDto ou) {
				return u.getNome().compareTo(ou.getNome());
			}

		});

		int start = (pageNumber - 1) * pageSize;
		int end = Math.min(start + pageSize, usuarios.size());

		List<UsuarioKeyCloakDto> ret = null;
		try {
			ret = usuarios.subList(start, end);
		} catch (Exception e) {
			// Lançar Exception erro de navegação
		}

		PageableRespDto<UsuarioKeyCloakDto> pageMap = new PageableRespDto<UsuarioKeyCloakDto>(pageNumber, pageSize, ret,
				pageNumber, usuarios.size(), pageSize);
		return pageMap;
	}

	public void remover(String id) throws NegocioException {
		UserResource userResource = keycloak.realm(props.getRealm()).users().get(id);
		try {
			userResource.remove();

		} catch (Exception e) {
			log.error("Erro no remover UsuarioKeyCloak", e);
			throw new NegocioException(MessageKeyEnum.MSG037); // Erro ao atualiar
		}
	}

	public void resetSenha(String id) throws NegocioException {
		UserResource userResource = keycloak.realm(props.getRealm()).users().get(id);
		CredentialRepresentation credential = new CredentialRepresentation();
		credential.setType(CredentialRepresentation.PASSWORD);
		credential.setValue(SENHA_DEFAULT);
		credential.setTemporary(true);
		userResource.resetPassword(credential);
		try {
			userResource.resetPassword(credential);
		} catch (Exception e) {
			log.error("Erro no resetSenha do UsuarioKeyCloak", e);
			throw new NegocioException(MessageKeyEnum.MSG038);
		}
	}

	public UsuarioKeyCloakDto obterUsuario(String id) throws NegocioException {
//		try {
		UserResource userResource = keycloak.realm(props.getRealm()).users().get(id);
		return convertUsusario(userResource.toRepresentation(), userResource.roles().getAll().getRealmMappings());
//		} catch (NotFoundException e) {
//			log.error("Erro no obterUsuario do UsuarioKeyCloak", e);
//			throw new NegocioException(MessageKeyEnum.MSG056);
//		}

	}

	public UsuarioKeyCloakDto userInfo() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		if (auth != null) {
			Jwt d = (Jwt) auth.getCredentials();

			Collection<? extends GrantedAuthority> authorities = auth.getAuthorities();
			String perfil = "";
			if (authorities != null && !authorities.isEmpty()) {
				for (GrantedAuthority grantedAuthority : authorities) {
					switch (grantedAuthority.getAuthority()) {
					case "ROLE_ROLES-PCAPACITACAO-ADMINISTRADOR": {
						perfil = PERFIL_ADMINISTRADOR;
						break;
					}
					case "ROLE_ROLES-PCAPACITACAO-ALUNO": {
						perfil = PERFIL_ALUNO;
						break;
					}
					case "ROLE_ROLES-PCAPACITACAO-INSTRUTOR": {
						perfil = PERFIL_INSTRUTOR;
						break;
					}

					}
				}
			}

			UsuarioKeyCloakDto usuarioDto = new UsuarioKeyCloakDto(auth.getName(), d.getClaim("preferred_username"),
					d.getClaim("name"), d.getClaim("email"), perfil, null, null);
			return usuarioDto;
		}
		return null;
	}

	private void convertCampoNome(UsuarioKeyCloakDto body, UserRepresentation user) {
		String nomeUsuario = body.getNome().trim();
		String firstName = "";
		String lastName = "";
		String[] partNome = nomeUsuario.split(" ");

		if (partNome.length == 1) {
			firstName = nomeUsuario;
		} else {
			firstName = partNome[0];
			lastName = nomeUsuario.replace(firstName, "").trim();
		}
		user.setFirstName(firstName);
		user.setLastName(lastName);
	}

	private UsuarioKeyCloakDto convertUsusario(UserRepresentation u, List<RoleRepresentation> roles) {
		String perfil = "";

		if (roles != null) {
			perfil = oberPerfil(roles, perfil);
		}

		var usuarioDto = new UsuarioKeyCloakDto(u.getId(), u.getUsername(),
				u.getFirstName()
						+ ((u.getLastName() != null && !u.getLastName().isBlank()) ? " " + u.getLastName() : ""),
				u.getEmail(), perfil, null, u.isEnabled());
		return usuarioDto;
	}

	private Optional<RoleRepresentation> obterRole(String perfil) {
		final Optional<RoleRepresentation> first = keycloak.realm(props.getRealm()).roles().list().stream()
				.filter((r) -> r.getName().equals("roles-pcapacitacao-" + perfil)).findFirst();
		return first;
	}

	private Boolean isAdmUser(UserRepresentation u) {
		if (u.getUsername().equals("pcapacitacaoadm") || u.getUsername().equals("pcapacitacao-adm-user")) {
			return true;
		}
		return false;
	}

	private Boolean filtroPesquisa(String usuario, UserRepresentation u) {
		if (usuario != null) {
			if (!u.getFirstName().contains(usuario) && !u.getLastName().contains(usuario)
					&& !u.getUsername().contains(usuario) && !u.getEmail().contains(usuario)) {
				return false;
			}
		}
		return true;
	}

	private String oberPerfil(List<RoleRepresentation> roles, String perfil) {
		if (roles.stream().filter((r) -> r.getName().equals("roles-pcapacitacao-administrador")).count() > 0) {
			perfil = PERFIL_ADMINISTRADOR;
		} else if (roles.stream().filter((r) -> r.getName().equals("roles-pcapacitacao-aluno")).count() > 0) {
			perfil = PERFIL_ALUNO;
		} else if (roles.stream().filter((r) -> r.getName().equals("roles-pcapacitacao-instrutor")).count() > 0) {
			perfil = PERFIL_INSTRUTOR;
		}
		return perfil;
	}

	public Boolean alterarSenha(String idUsuario, String senha) throws NegocioException {

		try {

			UserResource userResource = keycloak.realm(props.getRealm()).users().get(idUsuario);

			UserRepresentation user = userResource.toRepresentation();

			CredentialRepresentation credential = new CredentialRepresentation();
			credential.setType(CredentialRepresentation.PASSWORD);
			credential.setValue(senha);
			credential.setTemporary(false);
			user.setCredentials(Arrays.asList(credential));

			userResource.update(user);

		} catch (Exception e) {
			log.error("Erro na atualização do UsuarioKeyCloak", e);
			throw new NegocioException(MessageKeyEnum.MSG031);
		}
		return true;

	}

}
