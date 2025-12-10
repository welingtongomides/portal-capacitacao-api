package br.gov.rj.pcapacitacao.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaPerfilRejeicaoReqDto;
import br.gov.rj.pcapacitacao.model.entity.ContaPerfilEntity;
import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;
import br.gov.rj.pcapacitacao.repository.ContaPerfilRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class ContaPerfilService {
	
	private final ContaPerfilRepository contaPerfilRepository;

	private final UsuarioKeyCloakService usuarioKeyCloakService;
	
	private final PerfilKeycloakService perfilKeycloakService;

	@Transactional(rollbackFor = Exception.class)
	public void aprovar(Long id) throws ApplicationException {
		ContaPerfilEntity contaPerfilEntity  = contaPerfilRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		contaPerfilEntity.setStatus(TipoStatusPerfilEnum.APROVADO);
		contaPerfilEntity.setHabilitado(true);
				
		usuarioKeyCloakService.habilitar(contaPerfilEntity.getConta().getIdKeyCloak(), true);
		perfilKeycloakService.vincularUsuarioPerfil(contaPerfilEntity.getConta().getIdKeyCloak(), contaPerfilEntity.getIdKeyCloak());
		
		contaPerfilRepository.save(contaPerfilEntity);
	}
	
	@Transactional(rollbackFor = Exception.class)
	public void reprovar(Long id, ContaPerfilRejeicaoReqDto dto) throws ApplicationException {
		ContaPerfilEntity contaPerfilEntity  = contaPerfilRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		contaPerfilEntity.setStatus(TipoStatusPerfilEnum.REPROVADO);
		contaPerfilEntity.setHabilitado(false);
		contaPerfilEntity.setMotivoRejeicao(dto.getMotivoRejeicao());
			
		perfilKeycloakService.removerPerfilDoUsuario(contaPerfilEntity.getConta().getIdKeyCloak(), contaPerfilEntity.getIdKeyCloak());
		
		contaPerfilRepository.save(contaPerfilEntity);
	}
	
	@Transactional(rollbackFor = Exception.class)
	public void habilitar(Long id) throws ApplicationException {
		ContaPerfilEntity contaPerfilEntity  = contaPerfilRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		contaPerfilEntity.setHabilitado(true);
				
		perfilKeycloakService.vincularUsuarioPerfil(contaPerfilEntity.getConta().getIdKeyCloak(), contaPerfilEntity.getIdKeyCloak());
		
		contaPerfilRepository.save(contaPerfilEntity);
	}
	
	@Transactional(rollbackFor = Exception.class)
	public void desabilitar(Long id) throws ApplicationException {
		ContaPerfilEntity contaPerfilEntity  = contaPerfilRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		contaPerfilEntity.setHabilitado(false);
				
		perfilKeycloakService.removerPerfilDoUsuario(contaPerfilEntity.getConta().getIdKeyCloak(), contaPerfilEntity.getIdKeyCloak());
		
		contaPerfilRepository.save(contaPerfilEntity);
	}
	
	
}
