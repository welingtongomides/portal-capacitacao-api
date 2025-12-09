package br.gov.rj.pcapacitacao.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.ContaPerfilEntity;
import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;
import br.gov.rj.pcapacitacao.repository.ContaPerfilRepository;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class ContaPerfilService {

	private final ContaRepository contaRepository;
	
	private final ContaPerfilRepository contaPerfilRepository;

	private final UsuarioKeyCloakService usuarioKeyCloakService;
	
	private final PerfilKeycloakService perfilKeycloakService;


	@Transactional(rollbackFor = Exception.class)
	public void aprovar(Long id) throws ApplicationException {
		ContaPerfilEntity contaPerfilEntity  = contaPerfilRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		contaPerfilEntity.setStatus(TipoStatusPerfilEnum.APROVADO);
		contaPerfilEntity.setHabilitado(true);
				
		ContaEntity contaEntity = contaRepository.findById(contaPerfilEntity.getConta().getId()).orElseThrow(() -> new RecursoNaoEncontradoException());
		usuarioKeyCloakService.habilitar(contaEntity.getIdKeyCloak(), true);
		perfilKeycloakService.vincularUsuarioPerfil(contaEntity.getIdKeyCloak(), contaPerfilEntity.getIdKeyCloak());
		
		contaPerfilRepository.save(contaPerfilEntity);
	}
	
	@Transactional(rollbackFor = Exception.class)
	public void reprovar(Long id, String motivoRejeicao) throws ApplicationException {
		ContaPerfilEntity contaPerfilEntity  = contaPerfilRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		contaPerfilEntity.setStatus(TipoStatusPerfilEnum.REPROVADO);
		contaPerfilEntity.setHabilitado(false);
		contaPerfilEntity.setMotivoRejeicao(motivoRejeicao);
				
		ContaEntity contaEntity = contaRepository.findById(contaPerfilEntity.getConta().getId()).orElseThrow(() -> new RecursoNaoEncontradoException());
		perfilKeycloakService.removerPerfilDoUsuario(contaEntity.getIdKeyCloak(), contaPerfilEntity.getIdKeyCloak());
		
		contaPerfilRepository.save(contaPerfilEntity);
	}
	
	@Transactional(rollbackFor = Exception.class)
	public void habilitar(Long id) throws ApplicationException {
		ContaPerfilEntity contaPerfilEntity  = contaPerfilRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		contaPerfilEntity.setHabilitado(true);
				
		ContaEntity contaEntity = contaRepository.findById(contaPerfilEntity.getConta().getId()).orElseThrow(() -> new RecursoNaoEncontradoException());
		perfilKeycloakService.vincularUsuarioPerfil(contaEntity.getIdKeyCloak(), contaPerfilEntity.getIdKeyCloak());
		
		contaPerfilRepository.save(contaPerfilEntity);
	}
	
	@Transactional(rollbackFor = Exception.class)
	public void desabilitar(Long id) throws ApplicationException {
		ContaPerfilEntity contaPerfilEntity  = contaPerfilRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		contaPerfilEntity.setHabilitado(false);
				
		ContaEntity contaEntity = contaRepository.findById(contaPerfilEntity.getConta().getId()).orElseThrow(() -> new RecursoNaoEncontradoException());
		perfilKeycloakService.removerPerfilDoUsuario(contaEntity.getIdKeyCloak(), contaPerfilEntity.getIdKeyCloak());
		
		contaPerfilRepository.save(contaPerfilEntity);
	}
	
	
}
