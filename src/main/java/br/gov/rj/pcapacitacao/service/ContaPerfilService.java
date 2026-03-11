package br.gov.rj.pcapacitacao.service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaPerfilFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaPerfilListDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaPerfilRejeicaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.MeusPerfisFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.conta.PerfilLogadoReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.PerfilVinculoReqDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.ContaPerfilEntity;
import br.gov.rj.pcapacitacao.model.entity.PerfilLogadoEntity;
import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;
import br.gov.rj.pcapacitacao.model.mapper.ContaMapper;
import br.gov.rj.pcapacitacao.repository.ContaPerfilRepository;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import br.gov.rj.pcapacitacao.repository.PerfilLogadoRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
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
	private final ContaMapper contaMapper;
	private final UsuarioSessaoService usuarioSessaoService;
	private final PerfilLogadoRepository perfilLogadoRepository;
	
	private static final String PERFIL_ALUNO = "Aluno";

	@Transactional(rollbackFor = Exception.class)
	public void aprovar(Long id) throws ApplicationException {

		ContaPerfilEntity contaPerfilEntity = contaPerfilRepository.findById(id)
				.orElseThrow(RecursoNaoEncontradoException::new);

		if (!(contaPerfilEntity.getStatus().getCodigo().equals(TipoStatusPerfilEnum.PENDENTE.getCodigo())
				|| contaPerfilEntity.getStatus().getCodigo().equals(TipoStatusPerfilEnum.REPROVADO.getCodigo()))) {
			throw new NegocioException(MessageKeyEnum.MSG058, contaPerfilEntity.getStatus().getDescricao());
		}

		contaPerfilEntity.setStatus(TipoStatusPerfilEnum.APROVADO);
		contaPerfilEntity.setHabilitado(true);
		contaPerfilEntity.setDataAprovacao(LocalDate.now());

		contaPerfilRepository.save(contaPerfilEntity);

		usuarioKeyCloakService.habilitar(contaPerfilEntity.getConta().getIdKeyCloak(), true);
		perfilKeycloakService.vincularUsuarioPerfil(contaPerfilEntity.getConta().getIdKeyCloak(),
				contaPerfilEntity.getIdKeyCloak());

	}

	@Transactional(rollbackFor = Exception.class)
	public void reprovar(Long id, ContaPerfilRejeicaoReqDto dto) throws ApplicationException {

		ContaPerfilEntity contaPerfilEntity = contaPerfilRepository.findById(id)
				.orElseThrow(RecursoNaoEncontradoException::new);

		if (!(contaPerfilEntity.getStatus().getCodigo().equals(TipoStatusPerfilEnum.PENDENTE.getCodigo())
				|| contaPerfilEntity.getStatus().getCodigo().equals(TipoStatusPerfilEnum.APROVADO.getCodigo()))) {
			throw new NegocioException(MessageKeyEnum.MSG058, contaPerfilEntity.getStatus().getDescricao());
		}

		contaPerfilEntity.setStatus(TipoStatusPerfilEnum.REPROVADO);
		contaPerfilEntity.setHabilitado(false);
		contaPerfilEntity.setDataReprovacao(LocalDate.now());
		contaPerfilEntity.setMotivoRejeicao(dto.getMotivoRejeicao());
		contaPerfilRepository.save(contaPerfilEntity);

		ContaEntity contaEntity =  contaPerfilEntity.getConta();
		
		if (!contaPossuiPerfilAprovado(contaEntity)){
			contaEntity.setHabilitado(false);
			contaRepository.save(contaEntity); 
			
			usuarioKeyCloakService.habilitar(contaEntity.getIdKeyCloak(), false);
		}
		
		perfilKeycloakService.removerPerfilDoUsuario(contaPerfilEntity.getConta().getIdKeyCloak(),
				contaPerfilEntity.getIdKeyCloak());

	}
		
	@Transactional(rollbackFor = Exception.class)
	public void remover(Long id) throws ApplicationException {

		ContaPerfilEntity contaPerfilEntity = contaPerfilRepository.findById(id)
				.orElseThrow(RecursoNaoEncontradoException::new);
		contaPerfilRepository.delete(contaPerfilEntity);
		perfilKeycloakService.removerPerfilDoUsuario(contaPerfilEntity.getConta().getIdKeyCloak(),
				contaPerfilEntity.getIdKeyCloak());

	}

	@Transactional(rollbackFor = Exception.class)
	public void habilitar(Long id) throws ApplicationException {
		ContaPerfilEntity contaPerfilEntity = contaPerfilRepository.findById(id)
				.orElseThrow(RecursoNaoEncontradoException::new);

		if (!(contaPerfilEntity.getStatus().getCodigo().equals(TipoStatusPerfilEnum.APROVADO.getCodigo())
				&& contaPerfilEntity.getHabilitado() == false)) {
			throw new NegocioException(MessageKeyEnum.MSG058, contaPerfilEntity.getStatus().getDescricao());
		}

		contaPerfilEntity.setHabilitado(true);
		contaPerfilRepository.save(contaPerfilEntity);
		perfilKeycloakService.vincularUsuarioPerfil(contaPerfilEntity.getConta().getIdKeyCloak(),
				contaPerfilEntity.getIdKeyCloak());

	}

	@Transactional(rollbackFor = Exception.class)
	public void desabilitar(Long id) throws ApplicationException {
		ContaPerfilEntity contaPerfilEntity = contaPerfilRepository.findById(id)
				.orElseThrow(RecursoNaoEncontradoException::new);

		if (!(contaPerfilEntity.getStatus().getCodigo().equals(TipoStatusPerfilEnum.APROVADO.getCodigo())
				&& contaPerfilEntity.getHabilitado() == true)) {
			throw new NegocioException(MessageKeyEnum.MSG058, contaPerfilEntity.getStatus().getDescricao());
		}

		contaPerfilEntity.setHabilitado(false);
		contaPerfilRepository.save(contaPerfilEntity);

		ContaEntity contaEntity =  contaPerfilEntity.getConta();
		
		if (!contaPossuiPerfilHabilitado(contaEntity)){
			contaEntity.setHabilitado(false);
			contaRepository.save(contaEntity); 
			
			usuarioKeyCloakService.habilitar(contaEntity.getIdKeyCloak(), false);
		}
		
		perfilKeycloakService.removerPerfilDoUsuario(contaPerfilEntity.getConta().getIdKeyCloak(),
				contaPerfilEntity.getIdKeyCloak());

	}

	public PageableRespDto<ContaPerfilListDto> pesquisarMeusPerfis(MeusPerfisFiltroDto filtro)
			throws ApplicationException {

		DynamicParameters parameters = DynamicParameters.get();
		parameters.appendLike("nome", null);
		parameters.append("email", null);
		parameters.append("cpf", usuarioSessaoService.obterUsuario().getCpf());
		parameters.append("status", Objects.nonNull(filtro.getStatus()) ? filtro.getStatus().getCodigo() : null);
		parameters.append("perfil", filtro.getPerfil());
		return pesquisar(parameters, filtro.getPageNumber(), filtro.getPageSize());
	}

	public PageableRespDto<ContaPerfilListDto> pesquisar(ContaPerfilFiltroDto filtro) throws ApplicationException {
		DynamicParameters parameters = DynamicParameters.get();
		parameters.appendLike("nome",
				filtro.getNomeUsuario() == null ? null : "%" + filtro.getNomeUsuario().toUpperCase() + "%");
		parameters.append("email", filtro.getEmailUsuario() == null ? null : filtro.getEmailUsuario().toUpperCase());
		parameters.append("cpf", filtro.getCpf());
		parameters.append("status", Objects.nonNull(filtro.getStatus()) ? filtro.getStatus().getCodigo() : null);
		parameters.append("perfil", filtro.getPerfil());

		return pesquisar(parameters, filtro.getPageNumber(), filtro.getPageSize());
	}

	private PageableRespDto<ContaPerfilListDto> pesquisar(DynamicParameters parameters, Integer pageNumber,
			Integer pageSize) throws NegocioException {
		Integer count = contaMapper
				.toInteger(contaPerfilRepository.findOneNative("contasperfis-paginado-count", parameters));

		PageableRespDto<ContaPerfilListDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, pageNumber, pageSize);

		List<ContaPerfilListDto> itens = contaMapper
				.toMapNativeContaPerfil(contaPerfilRepository.findNative("contasperfis-paginado", parameters));

		if (itens != null) {
			for (ContaPerfilListDto item : itens) {
				if (item.getIdKeyCloak() != null) {
					item.setPerfil(perfilKeycloakService.consultarNomePerfil(item.getIdKeyCloak()));
				}
			}
		}

		pageMap.setContent(itens);
		return pageMap;
	}

	public void trocarPerfilLogado(PerfilLogadoReqDto requestDto) throws ApplicationException {
		Long idConta = usuarioSessaoService.obterUsuario().getIdConta();
		PerfilLogadoEntity entity = perfilLogadoRepository.findById(idConta).orElse(new PerfilLogadoEntity());
		entity.setIdConta(idConta);
		entity.setIdPefil(requestDto.getIdPerfil());
		perfilLogadoRepository.save(entity);
	}

	public List<PerfilDto> obterPerfisSemVinculo(Long idConta) throws RecursoNaoEncontradoException {
		ContaEntity contaEntity = contaRepository.findById(idConta)
				.orElseThrow(RecursoNaoEncontradoException::new);

		List<ContaPerfilEntity> listaContaPerfil = contaPerfilRepository.findByConta(contaEntity);

		List<String> idsKeycloak = listaContaPerfil.stream()
				.filter(cp -> cp.getStatus() == TipoStatusPerfilEnum.PENDENTE
						|| cp.getStatus() == TipoStatusPerfilEnum.APROVADO)
				.map(ContaPerfilEntity::getIdKeyCloak).filter(Objects::nonNull).toList();
		List<PerfilDto> listarPerfis = perfilKeycloakService.listarPerfis();

		Set<String> idsKeycloakSet = new HashSet<>(idsKeycloak);
		listarPerfis.removeIf(perfil -> idsKeycloakSet.contains(perfil.getId()));
		return listarPerfis;
	}

	public void incluirVinculoPerfil(PerfilVinculoReqDto body) throws ApplicationException {
		ContaEntity contaEntity = contaRepository.findById(body.getIdConta())
				.orElseThrow(RecursoNaoEncontradoException::new);

	    verificaPerfilExisteNaConta(contaEntity,body.getIdPerfil());
		UsuarioSessaoDto usuario = usuarioSessaoService.obterUsuario();

		Boolean  aprovacaoAutomaticaPerfil = (usuario != null && usuario.isAdministrador());

		ContaPerfilEntity contaPerfilEntity = new ContaPerfilEntity();

		if (aprovacaoAutomaticaPerfil) {
			contaPerfilEntity.setHabilitado(true);
			contaPerfilEntity.setStatus(TipoStatusPerfilEnum.APROVADO);
			perfilKeycloakService.vincularUsuarioPerfil(contaEntity.getIdKeyCloak(),body.getIdPerfil());
			
		} else {
			contaPerfilEntity.setHabilitado(false);
			contaPerfilEntity.setStatus(TipoStatusPerfilEnum.PENDENTE);
		}

		contaPerfilEntity.setConta(contaEntity);
		contaPerfilEntity.setIdKeyCloak(body.getIdPerfil());

		contaPerfilRepository.save(contaPerfilEntity);
	}

	public void incluirVinculoPerfilUsuarioLogado(PerfilLogadoReqDto body) throws ApplicationException {
		Long idConta = usuarioSessaoService.obterUsuario().getIdConta();
		incluirVinculoPerfil(new PerfilVinculoReqDto(body.getIdPerfil(), idConta));
	}
	
	private void verificaPerfilExisteNaConta(ContaEntity contaEntity, String idPerfil) throws ApplicationException {
		if (contaEntity.getPerfis() != null) {
			for (ContaPerfilEntity perfil : contaEntity.getPerfis()) {
				if (perfil.getIdKeyCloak().equals(idPerfil)) {
					throw new NegocioException(MessageKeyEnum.MSG059,
							perfilKeycloakService.consultarNomePerfil(perfil.getIdKeyCloak()));
				}
			}
		}
	}

	private Boolean verificaAprovacaoAutomatica(ContaEntity contaEntity, String idPerfil) throws NegocioException {
		return perfilPossuiAprovacaoAutomatica(idPerfil) && contaPossuiPerfilHabilitado(contaEntity);
		
	}

	private Boolean perfilPossuiAprovacaoAutomatica(String idPerfil) throws NegocioException {
		
		String nomePerfil = perfilKeycloakService.consultarNomePerfil(idPerfil);
		
		if(PERFIL_ALUNO.equals(nomePerfil)) {
			return true;
		}
		return false;
		
	}

	private Boolean contaPossuiPerfilHabilitado(ContaEntity contaEntity) {
		if (contaEntity.getPerfis() != null) {
			for (ContaPerfilEntity perfil : contaEntity.getPerfis()) {
				if (perfil.getHabilitado()) {
					return true;
				}
			}
		} 
		return false;
	}

	private Boolean contaPossuiPerfilAprovado(ContaEntity contaEntity) {
		if (contaEntity.getPerfis() != null) {
			for (ContaPerfilEntity perfil : contaEntity.getPerfis()) {
				if (perfil.getStatus() == TipoStatusPerfilEnum.APROVADO) {
					return true;
				}
			}
		} 
		return false;
	}
	
}
