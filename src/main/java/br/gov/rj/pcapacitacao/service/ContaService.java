package br.gov.rj.pcapacitacao.service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaRespDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.mapper.ContaMapper;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class ContaService {

	private ContaRepository contaRepository;

	private ContaMapper contaMapper;

	public ContaRespDto incluir(ContaReqDto requestDto) throws ApplicationException{

		if (contaRepository.cpfJaCadastradado(requestDto.getNumeroCpf())) {
			throw new NegocioException(MessageKeyEnum.MSG050);
		}

		verificaVinculoComoServidor(requestDto.getNumeroCpf()); 
		validarSenha(requestDto.getSenha());
		
		ContaEntity entity = contaMapper.toEntity(requestDto);

		contaRepository.save(entity);
		return contaMapper.toDto(entity);

	}

	public ContaRespDto alterar(ContaReqDto requestDto) throws ApplicationException{

		if (requestDto.getId() == null) {
			throw new NegocioException(MessageKeyEnum.ID_INVALIDO); 
		}

		ContaEntity entity = contaMapper.toEntity(requestDto);

		contaRepository.save(entity);
		return contaMapper.toDto(entity);

	}
	
	public void remover(Long id) throws ApplicationException {
		
		if (!contaRepository.existsById(id)) {
			throw new RecursoNaoEncontradoException();
		}

		contaRepository.deleteById(id);

	}
	
	public ContaRespDto obterConta(Long id) throws ApplicationException {
		ContaEntity entity = contaRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		return contaMapper.toDto(entity);

	}
	
	private Boolean incluir(UsuarioDto body) throws NegocioException {
		if (body.getId() != null) {
			throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
		}

		List<UserRepresentation> usersSearch = keycloak.realm(props.getRealm()).users().search(body.getUsername());

		if (usersSearch != null && !usersSearch.isEmpty()) {
			throw new NegocioException(MessageKeyEnum.ID_INVALIDO);// Usuario já cadastrado
		}
		try {

			CredentialRepresentation credential = new CredentialRepresentation();
			credential.setType(CredentialRepresentation.PASSWORD);
			credential.setValue(SENHA_DEFAULT);
			credential.setTemporary(true);
			UserRepresentation user = new UserRepresentation();
			user.singleAttribute("locale", "pt-BR");
			user.setUsername(body.getUsername());
			user.setEmail(body.getEmail());
			convertCampoNome(body, user);
			user.setEnabled(true);
			user.setCredentials(Arrays.asList(credential));

			Response response = keycloak.realm(props.getRealm()).users().create(user);
			final int status = response.getStatus();

			if (status == HttpStatus.CREATED.value()) {

				String userId = CreatedResponseUtil.getCreatedId(response);

				UserResource userResource = keycloak.realm(props.getRealm()).users().get(userId);

				userResource.roles().realmLevel().add(Arrays.asList(obterRole(body.getPerfil()).get()));

			} else {
				throw new NegocioException(MessageKeyEnum.MSG035);
			}
		} catch (Exception e) {
			throw new NegocioException(MessageKeyEnum.MSG035);
		}

		return true;
	}

	
	private void validarSenha(String senha) throws ApplicationException {
        if (senha == null) {
        	throw new NegocioException(MessageKeyEnum.MSG051);
        }

        String regex = "^(?=.*[A-Z])(?=.*[!@#$%^&*-])(?=.*[0-9]).{1,10}$";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(senha);

        if(!matcher.matches()){
        	throw new NegocioException(MessageKeyEnum.MSG051);
        }
    }
	
    //TODO: falta verificar como fazer a consulta se o usuário eh um servidor publico.
	private void verificaVinculoComoServidor(String numeroCPF) {
    	
    }
	
}
