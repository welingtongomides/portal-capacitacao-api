package br.gov.rj.pcapacitacao.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.GroupResource;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.representations.idm.GroupRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.config.props.KeycloakProperties;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PermissaoDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Data
@Slf4j
public class PerfilKeycloakService {

	@Autowired
	private final Keycloak keycloak;

	@Autowired
	private final KeycloakProperties props;

	public List<PerfilDto> listarPerfis() {
		List<PerfilDto> perfis = new ArrayList<>();

		keycloak.realm(props.getRealm()).groups().groups().forEach(g -> perfis.add(convertPerfil(g)));
		
		return perfis;
	}

	public String criarPerfil(String nome) throws NegocioException {
		try {
			RealmResource realm = keycloak.realm(props.getRealm());

			GroupRepresentation group = new GroupRepresentation();
			group.setName(nome);

			var response = realm.groups().add(group);

			if (response.getStatus() == HttpStatus.CREATED.value()) {
				return response.getLocation().getPath().replaceAll(".*/", "");
			}

			throw new NegocioException(MessageKeyEnum.MSG018);
		} catch (Exception e) {
			log.error("Erro ao criar perfil", e);
			throw new NegocioException(MessageKeyEnum.MSG018);
		}
	}

	public void alterarPerfil(String perfilId, String novoNome) throws NegocioException {
		try {
			GroupResource group = keycloak.realm(props.getRealm()).groups().group(perfilId);
			GroupRepresentation rep = group.toRepresentation();
			rep.setName(novoNome);
			group.update(rep);
		} catch (Exception e) {
			log.error("Erro ao alterar perfil", e);
			throw new NegocioException(MessageKeyEnum.MSG034);
		}
	}

	public String consultarNomePerfil(String perfilId) throws NegocioException {
		try {
			GroupResource group = keycloak.realm(props.getRealm()).groups().group(perfilId);
			GroupRepresentation rep = group.toRepresentation();
			return rep.getName();
			
		} catch (Exception e) {
			log.error("Erro ao consultar perfil", e);
			throw new NegocioException(MessageKeyEnum.MSG022);
		}
	}

	
	public void removerPerfil(String perfilId) throws NegocioException {
		try {
			RealmResource realm = keycloak.realm(props.getRealm());

			realm.users().list().forEach(u -> {
				UserResource user = realm.users().get(u.getId());
				user.leaveGroup(perfilId);
			});

			realm.groups().group(perfilId).remove();

		} catch (Exception e) {
			log.error("Erro ao remover perfil", e);
			throw new NegocioException(MessageKeyEnum.MSG037);
		}
	}

	public void vincularUsuarioPerfil(String userId, String perfilId) throws NegocioException {
		try {
			keycloak.realm(props.getRealm()).users().get(userId).joinGroup(perfilId);
		} catch (Exception e) {
			log.error("Erro ao vincular usuário ao perfil", e);
			throw new NegocioException(MessageKeyEnum.MSG021);
		}
	}
	
	public void removerPerfilDoUsuario(String userId, String perfilId) throws NegocioException {
	    try {
	        RealmResource realm = keycloak.realm(props.getRealm());

	        UserResource user = realm.users().get(userId);

	        user.leaveGroup(perfilId);

	    } catch (Exception e) {
	        log.error("Erro ao remover perfil do usuário", e);
	        throw new NegocioException(MessageKeyEnum.MSG036);
	    }
	}

	public List<PermissaoDto> listarPermissoesPerfil(String perfilId) throws NegocioException {
		try {
			GroupResource group = keycloak.realm(props.getRealm()).groups().group(perfilId);

			List<PermissaoDto> permissoes = new ArrayList<>();

			group.roles().realmLevel().listAll().forEach(r -> permissoes.add(convertPermissao(r)));

			return permissoes;

		} catch (Exception e) {
			log.error("Erro ao listar permissões do perfil", e);
			throw new NegocioException(MessageKeyEnum.MSG020);
		}
	}

	public List<PermissaoDto> listarTodasPermissoes() {
		List<PermissaoDto> permissoes = new ArrayList<>();

		keycloak.realm(props.getRealm()).roles().list().forEach(r -> permissoes.add(convertPermissao(r)));

		return permissoes;
	}

	public void adicionarPermissaoPorNomePerfil(String perfilId, String permissaoNome) throws NegocioException {
		try {
			RealmResource realm = keycloak.realm(props.getRealm());
			GroupResource group = realm.groups().group(perfilId);

			Optional<RoleRepresentation> role = realm.roles().list().stream()
					.filter(r -> r.getName().equals(permissaoNome)).findFirst();

			group.roles().realmLevel().add(Arrays.asList(role.get()));

		} catch (Exception e) {
			log.error("Erro ao adicionar permissão ao perfil", e);
			throw new NegocioException(MessageKeyEnum.MSG032);
		}
	}
	
	public void adicionarPermissaoPorIdPerfil(String perfilId, String permissaoId) throws NegocioException {
		try {
			RealmResource realm = keycloak.realm(props.getRealm());
			GroupResource group = realm.groups().group(perfilId);

			Optional<RoleRepresentation> role = realm.roles().list().stream()
					.filter(r -> r.getId().equals(permissaoId)).findFirst();

			group.roles().realmLevel().add(Arrays.asList(role.get()));

		} catch (Exception e) {
			log.error("Erro ao adicionar permissão ao perfil", e);
			throw new NegocioException(MessageKeyEnum.MSG032);
		}
	}

	public void removerPermissaoPorIdPerfil(String perfilId, String permissaoId) throws NegocioException {
		try {
			RealmResource realm = keycloak.realm(props.getRealm());
			GroupResource group = realm.groups().group(perfilId);

			Optional<RoleRepresentation> role = realm.roles().list().stream()
					.filter(r -> r.getId().equals(permissaoId)).findFirst();

			group.roles().realmLevel().remove(Arrays.asList(role.get()));

		} catch (Exception e) {
			log.error("Erro ao remover permissão ao perfil", e);
			throw new NegocioException(MessageKeyEnum.MSG029);
		}
	}
	
	public void adicionarVariasPermissoesPorNomePerfil(String perfilId, List<String> permissoesNome) throws NegocioException {

		try {
			RealmResource realm = keycloak.realm(props.getRealm());
			GroupResource group = realm.groups().group(perfilId);

			List<RoleRepresentation> roles = new ArrayList<>();

			for (String nome : permissoesNome) {
				realm.roles().list().stream().filter(r -> r.getName().equals(nome)).findFirst().ifPresent(roles::add);
			}

			group.roles().realmLevel().add(roles);

		} catch (Exception e) {
			log.error("Erro ao adicionar múltiplas permissões ao perfil por nome", e);
			throw new NegocioException(MessageKeyEnum.MSG033);
		}
	}
	

	public void adicionarVariasPermissoesPorIdPerfil(String perfilId, List<String> permissoesId) throws NegocioException {

		try {
			RealmResource realm = keycloak.realm(props.getRealm());
			GroupResource group = realm.groups().group(perfilId);

			List<RoleRepresentation> roles = new ArrayList<>();

			for (String id : permissoesId) {
				realm.roles().list().stream().filter(r -> r.getId().equals(id)).findFirst().ifPresent(roles::add);
			}

			group.roles().realmLevel().add(roles);

		} catch (Exception e) {
			log.error("Erro ao adicionar múltiplas permissões ao perfil por ID", e);
			throw new NegocioException(MessageKeyEnum.MSG033);
		}
	}
	
	
	public List<PerfilDto> listarPerfisDoUsuario(String userId) throws NegocioException {
	    try {
	        RealmResource realm = keycloak.realm(props.getRealm());

	        UserResource user = realm.users().get(userId);

	        List<GroupRepresentation> grupos = user.groups();

	        List<PerfilDto> perfis = new ArrayList<>();

	        for (GroupRepresentation grupo : grupos) {
	            perfis.add(convertPerfil(grupo));
	        }

	        perfis.sort(Comparator.comparing(PerfilDto::getNome));
	        
	        return perfis;

	    } catch (Exception e) {
	        log.error("Erro ao listar perfis do usuário", e);
	        throw new NegocioException(MessageKeyEnum.MSG019);
	    }
	}


	private PerfilDto convertPerfil(GroupRepresentation grupo) {
		return new PerfilDto(grupo.getId(), grupo.getName());
	}

	private PermissaoDto convertPermissao(RoleRepresentation role) {
		return new PermissaoDto(role.getId(), role.getName(), role.getDescription(), null);
	}
}
