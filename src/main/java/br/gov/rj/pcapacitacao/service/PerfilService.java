package br.gov.rj.pcapacitacao.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.FuncionalidadeDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilReqDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PermissaoDto;
import br.gov.rj.pcapacitacao.model.entity.ContaPerfilEntity;
import br.gov.rj.pcapacitacao.model.enums.FuncionalidadeEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;
import br.gov.rj.pcapacitacao.repository.ContaPerfilRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class PerfilService {
	private static final String PERMISSAO_ADMINISTRADOR = "default-roles-pcapacitacao-realm";
	private static final String PERFIL_ALUNO = "Aluno";
	private static final String PERFIL_ADMINISTRADOR = "Administrador";
	private static final String PERFIL_INSTRUTOR= "Instrutor";
	private static final String PREFIXO_ROLES= "role";
	

	private final PerfilKeycloakService perfilKeycloakService;
	private final ContaPerfilRepository contaPerfilRepository;

	public List<PerfilDto> listarPerfis() {
		List<PerfilDto> perfis = perfilKeycloakService.listarPerfis();
		if (perfis != null) {
			perfis.sort(Comparator.comparing(PerfilDto::getNome));
		}
		return perfis;
	}

	public PerfilDto obter(String id) throws RecursoNaoEncontradoException {
		List<PerfilDto> perfis = listarPerfis();

		if (perfis == null || perfis.isEmpty()) {
			throw new RecursoNaoEncontradoException();
		}

		PerfilDto perfil = null;

		for (PerfilDto p : perfis) {
			if (p.getId().equals(id)) {
				perfil = p;
				break;
			}
		}

		if (perfil == null) {
			throw new RecursoNaoEncontradoException();
		}

		return perfil;
	}

	public PageableRespDto<PerfilDto> pesquisar(PerfilFiltroDto filtro) {

		List<PerfilDto> perfis = listarPerfis();

		if (filtro.getNome() != null && !filtro.getNome().isBlank()) {
			String nomeFiltro = filtro.getNome().toLowerCase();

			perfis = perfis.stream().filter(p -> p.getNome() != null && p.getNome().toLowerCase().contains(nomeFiltro))
					.toList();
		}

		int totalElements = perfis.size();

		int pageNumber = Math.max(filtro.getPageNumber() - 1, 0);
		int pageSize = filtro.getPageSize();

		int fromIndex = pageNumber * pageSize;
		int toIndex = Math.min(fromIndex + pageSize, totalElements);

		List<PerfilDto> pageContent = fromIndex >= totalElements ? List.of() : perfis.subList(fromIndex, toIndex);

		PageableRespDto<PerfilDto> response = new PageableRespDto<>();
		response.setPageNumber(pageNumber + 1);
		response.setPageSize(pageSize);
		response.setTotalElements(totalElements);
		response.setTotalPages((int) Math.ceil((double) totalElements / pageSize));
		response.setContent(pageContent);

		return response;
	}

	public List<PerfilDto> listarPerfis(String nome) {
		List<PerfilDto> perfis = listarPerfis();
		List<PerfilDto> perfisFiltrado = new ArrayList<PerfilDto>();
		if (perfis != null) {
			perfis.forEach(perfil -> {
				if (perfil.getNome().toUpperCase().equals(nome.trim().toUpperCase())) {
					perfisFiltrado.add(perfil);
				}
			});

			perfisFiltrado.sort(Comparator.comparing(PerfilDto::getNome));
		}

		return perfisFiltrado;
	}

	public List<PermissaoDto> listarTodasPermissoes() {
		List<PermissaoDto> permissoes = perfilKeycloakService.listarTodasPermissoes();

		if (permissoes != null) {
			permissoes.removeIf(p -> p.getNome().equals(PERMISSAO_ADMINISTRADOR));
			permissoes.removeIf(p -> !p.getNome().startsWith(PREFIXO_ROLES));
		}
		return permissoes;
	}

	@Transactional(rollbackFor = Exception.class)
	public void incluir(PerfilReqDto requestDto) throws ApplicationException {
		List<PerfilDto> listaPerfis = listarPerfis(requestDto.getNome());
		if (!listaPerfis.isEmpty()) {
			throw new NegocioException(MessageKeyEnum.MSG023);
		}

		String pefilId = perfilKeycloakService.criarPerfil(requestDto.getNome());
		perfilKeycloakService.adicionarVariasPermissoesPorIdPerfil(pefilId, requestDto.getPermissoes());
	}

	@Transactional(rollbackFor = Exception.class)
	public void alterar(String id, PerfilReqDto requestDto) throws ApplicationException {
		List<PerfilDto> listaPerfis = listarPerfis(requestDto.getNome());
		List<String> permissoesAtuais = criarListaIdPermissoes(listarPermissoesPerfil(id));

		if (requestDto.getId() == null) {
			throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
		}

		if (!id.equals(requestDto.getId())) {
			throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
		}

	    String nomePerfilAtual =  perfilKeycloakService.consultarNomePerfil(id);
		
		if(!requestDto.getNome().trim().equalsIgnoreCase(nomePerfilAtual)) {
			if (!listaPerfis.isEmpty()) {
				throw new NegocioException(MessageKeyEnum.MSG023, listaPerfis.get(0).getNome());
			}
			verificaPodeAlterarNome(id);
			
		} 
			
		perfilKeycloakService.alterarPerfil(id, requestDto.getNome());

		for (String idPermissao : requestDto.getPermissoes()) {
			if (!permissoesAtuais.contains(idPermissao)) {
				perfilKeycloakService.adicionarPermissaoPorIdPerfil(id, idPermissao);
			}
		}

		for (String idPermissao : permissoesAtuais) {
			if (!requestDto.getPermissoes().contains(idPermissao)) {
				perfilKeycloakService.removerPermissaoPorIdPerfil(id, idPermissao);
			}
		}
	}

	@Transactional(rollbackFor = Exception.class)
	public void removerPerfil(String perfilId) throws NegocioException {

		List<ContaPerfilEntity> contaPerfilEntityList = contaPerfilRepository.findByIdKeyCloak(perfilId);
		verificaPodeExcluir(perfilId, contaPerfilEntityList); 
		
		contaPerfilRepository.deleteAll(contaPerfilEntityList);
		perfilKeycloakService.removerPerfil(perfilId);
	}


	private void verificaPodeExcluir(String perfilId, List<ContaPerfilEntity> contaPerfilEntityList) throws NegocioException {
		
		String nomePerfil =  perfilKeycloakService.consultarNomePerfil(perfilId);
		List<String> listPerfisNaoExcluir = new ArrayList<String>();
		listPerfisNaoExcluir.add(PERFIL_ADMINISTRADOR.toUpperCase());
		listPerfisNaoExcluir.add(PERFIL_ALUNO.toUpperCase());
		listPerfisNaoExcluir.add(PERFIL_INSTRUTOR.toUpperCase());

		if (listPerfisNaoExcluir.contains(nomePerfil.toUpperCase())) {
			throw new NegocioException(MessageKeyEnum.MSG024);
		}
		
		for(ContaPerfilEntity contaPerfilEntity: contaPerfilEntityList) {
			if(!contaPerfilEntity.getStatus().getCodigo().equals(TipoStatusPerfilEnum.REPROVADO.getCodigo())) {
				throw new NegocioException(MessageKeyEnum.MSG026);
			}
		}
	}

	private void verificaPodeAlterarNome(String perfilId) throws NegocioException {
		
		String nomePerfil =  perfilKeycloakService.consultarNomePerfil(perfilId);
		List<String> listPerfisNaoExcluir = new ArrayList<String>();
		listPerfisNaoExcluir.add(PERFIL_ADMINISTRADOR.toUpperCase());
		listPerfisNaoExcluir.add(PERFIL_ALUNO.toUpperCase());
		listPerfisNaoExcluir.add(PERFIL_INSTRUTOR.toUpperCase());
		
		if (listPerfisNaoExcluir.contains(nomePerfil.toUpperCase())) {
			throw new NegocioException(MessageKeyEnum.MSG027,nomePerfil);
		}
	}

	public List<PermissaoDto> listarPermissoesPerfil(String perfilId) throws NegocioException {
		return perfilKeycloakService.listarPermissoesPerfil(perfilId);
	}

	public List<FuncionalidadeDto> listarFuncionalidades() {
		return listarFuncionalidades(null);
	}

	public List<FuncionalidadeDto> listarFuncionalidadesPerfil(String perfilId) throws NegocioException {
		return listarFuncionalidades(listarPermissoesPerfil(perfilId));
	}

	public String criarPerfil(String nome) throws NegocioException {
		return perfilKeycloakService.criarPerfil(nome);
	}

	public void alterarPerfil(String perfilId, String novoNome) throws NegocioException {
		perfilKeycloakService.alterarPerfil(perfilId, novoNome);
	}

	public String consultarNomePerfil(String perfilId) throws NegocioException {
		return perfilKeycloakService.consultarNomePerfil(perfilId);
	}

	private List<String> criarListaIdPermissoes(List<PermissaoDto> permissoesAtuais) {
		List<String> idPermissoesList = new ArrayList<String>();
		permissoesAtuais.forEach(permissao -> {
			idPermissoesList.add(permissao.getId());
		});
		return idPermissoesList;
	}

	private List<FuncionalidadeDto> listarFuncionalidades(List<PermissaoDto> permissoesPerfil) {
		List<FuncionalidadeDto> funcionalidades = new ArrayList<FuncionalidadeDto>();
		List<PermissaoDto> permissoes = listarTodasPermissoes();
		if (permissoes != null) {
			permissoes.forEach(permissao -> {

				String chave = obterChaveFuncionalidade(permissao);

				if (Objects.nonNull(chave)) {

					FuncionalidadeDto funcionalidade = new FuncionalidadeDto();

					funcionalidade.setChave(chave);

					if (FuncionalidadeEnum.startWith(chave).isPresent()) {

						funcionalidade.setNome(FuncionalidadeEnum.startWith(chave).get().getDescricao());
					} else {
						funcionalidade.setNome("Outros");
					}

					if (funcionalidades.contains(funcionalidade)) {
						int index = funcionalidades.indexOf(funcionalidade);
						funcionalidade = funcionalidades.get(index);
						funcionalidade.getPermissoes().add(permissao);
					} else {
						funcionalidade.setPermissoes(new ArrayList<PermissaoDto>());
						funcionalidade.getPermissoes().add(permissao);
						funcionalidades.add(funcionalidade);
					}
					
					funcionalidade.getPermissoes().sort(Comparator.comparing(PermissaoDto::getNome));
				}
			});

			funcionalidades.sort(Comparator.comparing(FuncionalidadeDto::getNome));
		}

		return funcionalidades;
	}

	private String obterChaveFuncionalidade(PermissaoDto permissao) {

		if (permissao.getNome().contains("_")) {
			return permissao.getNome().split("_")[1];
		}

		return null;
	}

}
