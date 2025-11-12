package br.gov.rj.pcapacitacao.service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.UsuarioKeyCloakDto;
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

	private final ContaRepository contaRepository;

	private final ContaMapper contaMapper;
	
	private final UsuarioKeyCloakService usuarioService;

	public ContaRespDto incluir(ContaReqDto requestDto) throws ApplicationException{
	
		if (requestDto.getCpf() == null) {
			throw new NegocioException(MessageKeyEnum.MSG054);
		}
		if (contaRepository.cpfJaCadastradado(requestDto.getCpf())) {
			throw new NegocioException(MessageKeyEnum.MSG050);
		}
		if (contaRepository.emailJaCadastradado(requestDto.getEmailUsuario())) {
			throw new NegocioException(MessageKeyEnum.MSG053);
		}
        if(requestDto.getSenha() == null) {
        	throw new NegocioException(MessageKeyEnum.MSG052);
        }		
        validarSenha(requestDto.getSenha());
		
		verificaVinculoComoServidor(requestDto.getCpf()); 

		requestDto.setNomeUsuario(requestDto.getNomeUsuario().toUpperCase());
		
		ContaEntity entity = contaMapper.toEntity(requestDto);

		contaRepository.save(entity);
		requestDto.setId(entity.getId());
		
		//incluirUsuarioKeyCloak(requestDto);
		
		return contaMapper.toDto(entity);

	}

	public ContaRespDto alterar(Long id, ContaReqDto requestDto) throws ApplicationException{

		ContaEntity entity = contaRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		
		if (requestDto.getId() == null) {
			throw new NegocioException(MessageKeyEnum.ID_INVALIDO); 
		}

		if (!id.equals(requestDto.getId())) {
			throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
		}
		
		if (contaRepository.emailJaCadastradado(requestDto.getEmailUsuario())) {
			throw new NegocioException(MessageKeyEnum.MSG053);
		}

		if (requestDto.getSenha() != null) {
			validarSenha(requestDto.getSenha());
		}
		
		requestDto.setCpf(entity.getCpf()); 
		requestDto.setNomeUsuario(requestDto.getNomeUsuario().toUpperCase());
		
		entity = contaMapper.toEntity(requestDto);
		contaRepository.save(entity);
		
		//alterarUsuarioKeyCloak(requestDto);
		
		return contaMapper.toDto(entity);

	}
	
	public void remover(Long id) throws ApplicationException {
		
		if (!contaRepository.existsById(id)) {
			throw new RecursoNaoEncontradoException();
		}
		
		//removerUsuarioKeyCloak(id);
		
		contaRepository.deleteById(id);
	}

	public ContaRespDto obterConta(Long id) throws ApplicationException {
		ContaEntity entity = contaRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		return contaMapper.toDto(entity);

	}
	
	private Boolean incluirUsuarioKeyCloak(ContaReqDto requestDto) throws ApplicationException {
		UsuarioKeyCloakDto usuarioDto = new UsuarioKeyCloakDto(); 
		usuarioDto.setId(requestDto.getId().toString());
		usuarioDto.setPerfil(requestDto.getPerfil());
		usuarioDto.setUsername(requestDto.getNomeUsuario());
		usuarioDto.setEmail(requestDto.getEmailUsuario());
		usuarioDto.setSenha(requestDto.getSenha());
		return usuarioService.incluir(usuarioDto);
	}
	
	private Boolean alterarUsuarioKeyCloak(ContaReqDto requestDto) throws ApplicationException {
		UsuarioKeyCloakDto usuarioDto = new UsuarioKeyCloakDto(); 
		usuarioDto.setId(requestDto.getId().toString());
		usuarioDto.setPerfil(requestDto.getPerfil());
		usuarioDto.setUsername(requestDto.getNomeUsuario());
		usuarioDto.setEmail(requestDto.getEmailUsuario());
		usuarioDto.setSenha(requestDto.getSenha());
		return usuarioService.atualizar(usuarioDto);
	}
	
	private void removerUsuarioKeyCloak(Long id) throws ApplicationException {
		usuarioService.remover(id.toString());
	}

	private void validarSenha(String senha) throws ApplicationException {
        if (senha == null) {
        	throw new NegocioException(MessageKeyEnum.MSG051);
        }

        String regex = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*()_+\\-={}\\[\\]:;\"'<>,.?/|\\\\]).+$";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(senha);

        if(!matcher.matches()){
        	throw new NegocioException(MessageKeyEnum.MSG051);
        }
    }
	
    //TODO: falta verificar como fazer a consulta para verificar se  o usuário eh um servidor publico.
	private void verificaVinculoComoServidor(String numeroCPF) {
    	
    }
	
}
