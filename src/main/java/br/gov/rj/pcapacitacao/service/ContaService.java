package br.gov.rj.pcapacitacao.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaCursoFavoritoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaCursoFavoritoReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaCursoFavoritoRespDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaListDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaRespDto;
import br.gov.rj.pcapacitacao.model.dto.conta.TrocaSenhaReqDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoCatalogoDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioKeyCloakDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.model.entity.ContaCursoFavoritoEntity;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.ContaPerfilEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;
import br.gov.rj.pcapacitacao.model.mapper.ContaMapper;
import br.gov.rj.pcapacitacao.model.mapper.CursoMapper;
import br.gov.rj.pcapacitacao.repository.ContaCursoFavoritoRepository;
import br.gov.rj.pcapacitacao.repository.ContaPerfilRepository;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.PerfilLogadoRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class ContaService {

	private final ContaRepository contaRepository;
	private final ContaPerfilRepository contaPerfilRepository;
	private final InscricaoCursoRepository inscricaoCursoRepository;
	private final ContaMapper contaMapper;
	private final UsuarioKeyCloakService usuarioKeyCloakService;
	private final PerfilKeycloakService perfilKeycloakService;
	private final PerfilLogadoRepository perfilLogadoRepository;
	private final UsuarioSessaoService usuarioSessaoService;
	private final CursoRepository cursoRepository;
	private final ContaCursoFavoritoRepository contaCursoFavoritoRepository;
	private final CursoMapper cursoMapper;
	private static final String PERFIL_ALUNO = "Aluno";
	private static final String PERFIL_INSTRUTOR = "Instrutor";
	private static final String PERFIL_ADMINISTRADOR = "Administrador";


	@Transactional(rollbackFor = Exception.class)
	public ContaRespDto incluir(ContaReqDto requestDto) throws ApplicationException {
		ContaEntity entity;
		String idKeyCloak;

		if (requestDto.getCpf() == null) {
			throw new NegocioException(MessageKeyEnum.MSG054);
		}
		
		if (requestDto.getIdPerfil() == null) {
			throw new NegocioException(MessageKeyEnum.MSG057);
		}

		validarPerfilPublico(requestDto.getIdPerfil());
		
		if (contaRepository.cpfJaCadastradado(requestDto.getCpf())) {
			throw new NegocioException(MessageKeyEnum.MSG050);
		}
		if (contaRepository.emailJaCadastradado(requestDto.getEmailUsuario())) {
			throw new NegocioException(MessageKeyEnum.MSG053);
		}
		if (requestDto.getSenha() == null) {
			throw new NegocioException(MessageKeyEnum.MSG052);
		}
		
		validarSenha(requestDto.getSenha());
		validarNomeUsuario(requestDto.getNomeUsuario());

		verificaVinculoComoServidor(requestDto.getCpf());

		requestDto.setNomeUsuario(requestDto.getNomeUsuario().toUpperCase());

		entity = contaMapper.toEntity(requestDto);
		criaPerfil(entity,requestDto); 
		entity.setHabilitado(false);
		contaRepository.save(entity);
		requestDto.setId(entity.getId());

		idKeyCloak = incluirUsuarioKeyCloak(requestDto);
		entity.setIdKeyCloak(idKeyCloak);
		contaRepository.save(entity);
	
		return toDto(entity);

	}

	@Transactional(rollbackFor = Exception.class)
	public void adicionarPerfisConta(Long idConta, List<String> idPerfisList) throws ApplicationException {
		ContaEntity contaEntity = contaRepository.findById(idConta).orElseThrow(RecursoNaoEncontradoException::new);
		Boolean aprovacaoAutomaticaPerfil;
		verificaPerfilExisteNaConta(contaEntity, idPerfisList);

		if (idPerfisList != null) {
			for (String idPerfil : idPerfisList) {
				aprovacaoAutomaticaPerfil = verificaAprovacaoAutomatica(idPerfil);

				ContaPerfilEntity contaPerfilEntity = new ContaPerfilEntity();

				if (aprovacaoAutomaticaPerfil) {
					contaPerfilEntity.setHabilitado(true);
					contaPerfilEntity.setStatus(TipoStatusPerfilEnum.APROVADO);
				} else {
					contaPerfilEntity.setHabilitado(false);
					contaPerfilEntity.setStatus(TipoStatusPerfilEnum.PENDENTE);
				}

				contaPerfilEntity.setConta(contaEntity);
				contaPerfilEntity.setIdKeyCloak(idPerfil);

				contaPerfilRepository.save(contaPerfilEntity);

				if (aprovacaoAutomaticaPerfil) {
					perfilKeycloakService.vincularUsuarioPerfil(contaEntity.getIdKeyCloak(), idPerfil);
				}

			}
		}
	}
	
	private void verificaPerfilExisteNaConta(ContaEntity contaEntity, List<String> idPerfisList)
			throws ApplicationException {
		if (contaEntity.getPerfis() != null) {
			for (ContaPerfilEntity perfil : contaEntity.getPerfis()) {
				if (idPerfisList.contains(perfil.getIdKeyCloak())) {
					throw new NegocioException(MessageKeyEnum.MSG059, perfilKeycloakService.consultarNomePerfil(perfil.getIdKeyCloak()));
				}
			}
		}
	}
	
	private void criaPerfil(ContaEntity entity, ContaReqDto requestDto) {
		ContaPerfilEntity contaPerfilEntity = new ContaPerfilEntity();
		contaPerfilEntity.setHabilitado(false);
		contaPerfilEntity.setStatus(TipoStatusPerfilEnum.PENDENTE);
		contaPerfilEntity.setConta(entity);
		contaPerfilEntity.setIdKeyCloak(requestDto.getIdPerfil());
		
		if (entity.getPerfis() == null) {
			entity.setPerfis(new ArrayList<>());
		}
		
		entity.getPerfis().add(contaPerfilEntity);
	}
	
	@Transactional(rollbackFor = Exception.class)
	public void habilitar(Long id, Boolean habilitado) throws ApplicationException {
		ContaEntity entity = contaRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
		entity.setHabilitado(habilitado);
		contaRepository.save(entity); 
		
		usuarioKeyCloakService.habilitar(entity.getIdKeyCloak(), habilitado);
	}
	
	@Transactional(rollbackFor = Exception.class)
	public ContaRespDto alterar(Long id, ContaReqDto requestDto) throws ApplicationException{

		ContaEntity entity = contaRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);

		String idKeyCloak = entity.getIdKeyCloak();
		List<ContaPerfilEntity> perfis = entity.getPerfis();
		
		if (requestDto.getId() == null) {
			throw new NegocioException(MessageKeyEnum.ID_INVALIDO); 
		}

		if (!id.equals(requestDto.getId())) {
			throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
		}

		validarNomeUsuario(requestDto.getNomeUsuario());
		
		if(requestDto.getEmailUsuario() != null && !requestDto.getEmailUsuario().equals(entity.getEmailUsuario())) {
			if (contaRepository.emailJaCadastradado(requestDto.getEmailUsuario())) {
				throw new NegocioException(MessageKeyEnum.MSG053);
			} 
		} 

		requestDto.setCpf(entity.getCpf()); 
		requestDto.setNomeUsuario(requestDto.getNomeUsuario());

		entity.setCpf(requestDto.getCpf());
		entity.setNomeUsuario(requestDto.getNomeUsuario());
		entity.setEmailUsuario(requestDto.getEmailUsuario());
		entity.setTelefone(requestDto.getTelefone());
		entity.setCidade(requestDto.getCidade());
		entity.setPais(requestDto.getPais());
		entity.setOrgao(requestDto.getOrgao());
		entity.setDataNascimento(requestDto.getDataNascimento());
		entity.setUfOrgao(requestDto.getUfOrgao());
		entity.setVinculo(requestDto.getVinculo());
		entity.setEscolaridade(requestDto.getEscolaridade());
		entity.setGenero(requestDto.getGenero());
		entity.setEsfera(requestDto.getEsfera());
		entity.setPoder(requestDto.getPoder());
		entity.setTemFuncaoComissionada(requestDto.getTemFuncaoComissionada());
		entity.setFuncaoComissionada(requestDto.getFuncaoComissionada());

		entity.setIdKeyCloak(idKeyCloak);
		entity.setHabilitado(true);
		entity.setPerfis(perfis);

		contaRepository.save(entity);
		
		alterarUsuarioKeyCloak(requestDto, idKeyCloak);
		
		return toDto(entity);
	}
	
	@Transactional(rollbackFor = Exception.class)
	public void remover(Long id) throws ApplicationException {
		ContaEntity contaEntity = contaRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
		List<ContaPerfilEntity> listaContaPerfilEntity = contaPerfilRepository.findByConta(contaEntity);
		List<InscricaoCursoEntity> listaInscricaoCurso = inscricaoCursoRepository.obterInscricoesByConta(contaEntity.getId());
		List<InscricaoCursoEntity> listaInscricaoCursoAdm = inscricaoCursoRepository.obterInscricoesByContaAdm(contaEntity.getId());

		if (listaContaPerfilEntity != null) {
	        contaPerfilRepository.deleteAll(listaContaPerfilEntity);
	    }

		if (listaInscricaoCurso != null) {
	        inscricaoCursoRepository.deleteAll(listaInscricaoCurso);
	    }

		if (listaInscricaoCursoAdm != null) {
			inscricaoCursoRepository.deleteAll(listaInscricaoCursoAdm);
	    }
		
		contaRepository.deleteById(id);

		removerUsuarioKeyCloak(contaEntity.getIdKeyCloak());
	}

	public ContaRespDto obterConta(Long id) throws ApplicationException {
		ContaEntity entity = contaRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
		ContaRespDto response = toDto(entity);
		return response;

	}
	
	public ContaRespDto obterConta(String cpf) throws ApplicationException {
		ContaEntity entity = contaRepository.findByCpf(cpf).orElseThrow(RecursoNaoEncontradoException::new);
		ContaRespDto response = toDto(entity);
		return response;
	}
	
	public List<ContaRespDto> consultarContaPorNomeUsuario(String nomeUsuario) throws ApplicationException {
		List<ContaEntity> listEntity = contaRepository.consultarContaPorNomeUsuario(nomeUsuario);
		List<ContaRespDto> listContaRespDto = null;
		
		if(listEntity != null) {
			listContaRespDto =  new ArrayList<>();
            for(ContaEntity contaEntity:listEntity) {
            	listContaRespDto.add(toDto(contaEntity));
            }
		}
		
		return listContaRespDto;
	}
	
	public PageableRespDto<ContaListDto> pesquisar(ContaFiltroDto filtro) throws ApplicationException{

		DynamicParameters parameters = DynamicParameters.get();
		parameters.appendLike("nome", filtro.getNomeUsuario() == null ? null : "%" + filtro.getNomeUsuario().toUpperCase() + "%");
		parameters.appendLike("email", filtro.getEmailUsuario() == null ? null : "%" + filtro.getEmailUsuario().toUpperCase() + "%");
		parameters.append("cpf", filtro.getCpf());
		parameters.append("habilitado",  filtro.getHabilitado() == null ? null : (filtro.getHabilitado() ? "S" : "N"));
		parameters.append("dataInicio",  filtro.getDataInicio() == null ? null : filtro.getDataInicio());
		parameters.append("dataFim",  filtro.getDataFim() == null ? null : filtro.getDataFim());

		Integer count = contaMapper.toInteger(contaRepository.findOneNative("contas-paginado-count", parameters));

		PageableRespDto<ContaListDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

		List<ContaListDto> itens = contaMapper.toMapNativeConta(contaRepository.findNative("contas-paginado", parameters));
	
		verificaPodeHabilitar(itens);
		
		pageMap.setContent(itens);

		return pageMap;
	}
	
	private void verificaPodeHabilitar(List<ContaListDto> contas) throws ApplicationException {

		if (contas != null) {
			for (ContaListDto conta : contas) {
				conta.setPodeHabilitar(false);
				ContaEntity entity = contaRepository.findById(conta.getIdConta()).orElseThrow(RecursoNaoEncontradoException::new);
			    if(contaPossuiPerfilHabilitado(entity)) {
			    	conta.setPodeHabilitar(true);
			    }
			}
		}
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
	
	private String incluirUsuarioKeyCloak(ContaReqDto conta) throws ApplicationException {
		UsuarioKeyCloakDto usuarioDto = new UsuarioKeyCloakDto(); 
		usuarioDto.setUsername(conta.getCpf());
		usuarioDto.setNome(conta.getNomeUsuario());
		usuarioDto.setEmail(conta.getEmailUsuario());
		usuarioDto.setSenha(conta.getSenha());
		return usuarioKeyCloakService.incluir(usuarioDto);
	}
	
	private Boolean alterarUsuarioKeyCloak(ContaReqDto conta, String idKeyCloak) throws ApplicationException {
		UsuarioKeyCloakDto usuarioDto = new UsuarioKeyCloakDto(); 
		usuarioDto.setId(idKeyCloak);
		usuarioDto.setUsername(conta.getCpf());
		usuarioDto.setNome(conta.getNomeUsuario());
		usuarioDto.setEmail(conta.getEmailUsuario());
		usuarioDto.setSenha(conta.getSenha());
		return usuarioKeyCloakService.atualizar(usuarioDto);
	}
	
	private ContaRespDto toDto(ContaEntity entity) throws NegocioException {
		ContaRespDto response = contaMapper.toDto(entity);
		UsuarioKeyCloakDto usuarioKeyCloakDto = usuarioKeyCloakService.obterUsuario(entity.getIdKeyCloak());
		response.setHabilitado(usuarioKeyCloakDto.getHabilitado());
		response.setPerfil(usuarioKeyCloakDto.getPerfil());
		
		return response;
	}
	
	private void removerUsuarioKeyCloak(String idKeyCloak) throws ApplicationException {
		if(idKeyCloak != null) {
			usuarioKeyCloakService.remover(idKeyCloak);
		}
	}

	public void validarNomeUsuario(String nomeUsuario) throws ApplicationException{
	    String[] partes = nomeUsuario.trim().split("\\s+");

	    if(partes.length < 2) {
	    	throw new NegocioException(MessageKeyEnum.MSG025);
	    }
	}
	
	private void validarSenha(String senha) throws ApplicationException {
        if (senha == null) {
        	throw new NegocioException(MessageKeyEnum.MSG051);
        }
        
        if (senha.length() > 10) {
        	throw new NegocioException(MessageKeyEnum.MSG051);
        }

        String regex = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*()_+\\-={}\\[\\]:;\"'<>,.?/|\\\\]).+$";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(senha);

        if(!matcher.matches()){
        	throw new NegocioException(MessageKeyEnum.MSG051);
        }
    }
	
    //TODO: falta verificar como fazer a consulta para saber se  o usuário eh um servidor publico.
	private void verificaVinculoComoServidor(String numeroCPF) {
    	
    }
	
	private Boolean verificaAprovacaoAutomatica(String idPerfil) throws NegocioException {
		String nomePerfil = perfilKeycloakService.consultarNomePerfil(idPerfil);
        return PERFIL_ALUNO.equals(nomePerfil);
    }

	private void validarPerfilPublico(String idPerfil) throws NegocioException {
		String nomePerfil = perfilKeycloakService.consultarNomePerfil(idPerfil);
		if (nomePerfil == null) {
			throw new NegocioException(MessageKeyEnum.MSG214);
		}
		String nomeNormalizado = nomePerfil.trim();
		if (!PERFIL_ALUNO.equalsIgnoreCase(nomeNormalizado)
				&& !PERFIL_INSTRUTOR.equalsIgnoreCase(nomeNormalizado)
				&& !PERFIL_ADMINISTRADOR.equalsIgnoreCase(nomeNormalizado)) {
			throw new NegocioException(MessageKeyEnum.MSG214);
		}
	}

	public List<ContaRespDto> listaContasPerfisMantenedores() {
		List<PerfilDto> perfis = perfilKeycloakService.listarPerfis();
		List<String> perfisAdmInstrutor = perfis.stream().filter(p ->
								p.getNome().equalsIgnoreCase(UsuarioKeyCloakService.PERFIL_ADMINISTRADOR) ||
								p.getNome().equalsIgnoreCase(UsuarioKeyCloakService.PERFIL_INSTRUTOR))
				.toList().stream().map(PerfilDto::getId)
				.toList();
		List<ContaEntity> contasComPerfisKeycloak = contaRepository.findContasComPerfisKeycloak(perfisAdmInstrutor);
		return contaMapper.toDtoList(contasComPerfisKeycloak);
	}

	public void alterarSenha(UsuarioSessaoDto usuario, TrocaSenhaReqDto requestDto) throws ApplicationException {
		validarSenha(requestDto.getSenha());
		usuarioKeyCloakService.alterarSenha(usuario.getIdKeycloak(), requestDto.getSenha());
	}
	
	@Transactional(rollbackFor = Exception.class)
	public void incluirCursoFavorito(ContaCursoFavoritoReqDto requestDto) throws ApplicationException {
		
		Optional<ContaCursoFavoritoEntity> existeFavorito = contaCursoFavoritoRepository.findByConta_IdAndCurso_Id(requestDto.getIdConta(), requestDto.getIdCurso());
		
		if(!existeFavorito.isEmpty()) {
			throw new NegocioException(MessageKeyEnum.MSG215, existeFavorito.get().getCurso().getTituloCurso());
		}
		
		ContaEntity contaEntinty = contaRepository.findById(requestDto.getIdConta()).orElseThrow(RecursoNaoEncontradoException::new);
		CursoEntity cursoEntity = cursoRepository.findById(requestDto.getIdCurso()).orElseThrow(RecursoNaoEncontradoException::new);

		ContaCursoFavoritoEntity contaCursoFavorito = new ContaCursoFavoritoEntity();
		contaCursoFavorito.setConta(contaEntinty);
		contaCursoFavorito.setCurso(cursoEntity);
		
		contaCursoFavoritoRepository.save(contaCursoFavorito).getId();

	}
	
	@Transactional(rollbackFor = Exception.class)
	public void removerCursoFavorito(Long idConta, Long idCurso) {
		contaCursoFavoritoRepository.deleteByConta_IdAndCurso_Id(idConta, idCurso);
	}
	
	public PageableRespDto<CursoCatalogoDto> listarCursoFavorito(ContaCursoFavoritoFiltroDto filtro) throws ApplicationException{

		DynamicParameters parameters = DynamicParameters.get();
		parameters.append("idConta", filtro.getIdConta());
		parameters.appendSimNao("publicado", true);
		
		Integer count = cursoMapper.toInteger(cursoRepository.findOneNative("cursos-favorito-pesquisa-paginado-count", parameters));

        PageableRespDto<CursoCatalogoDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<CursoCatalogoDto> itens = cursoMapper.toMapNativeCursoCatalogo(cursoRepository.findNative("cursos-favorito-pesquisa-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
        
	}
	
	public ContaCursoFavoritoRespDto obterContaCursoFavorito(Long idConta, Long idCurso) throws ApplicationException {
		
		ContaCursoFavoritoEntity entity = contaCursoFavoritoRepository.findByConta_IdAndCurso_Id(idConta, idCurso)
				.orElseThrow(RecursoNaoEncontradoException::new);
		
		return contaMapper.toDto(entity);
		
	}
	
	
	
}
