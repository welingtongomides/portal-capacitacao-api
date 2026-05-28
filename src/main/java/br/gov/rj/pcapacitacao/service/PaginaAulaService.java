package br.gov.rj.pcapacitacao.service;

import static br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum.MSG042;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoReqDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.BlocoPaginaAulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaListaDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.AulaEntity;
import br.gov.rj.pcapacitacao.model.entity.BlocoPaginaAulaEntity;
import br.gov.rj.pcapacitacao.model.entity.PaginaAulaEntity;
import br.gov.rj.pcapacitacao.model.mapper.BlocoPaginaAulaMapper;
import br.gov.rj.pcapacitacao.model.mapper.PaginaAulaMapper;
import br.gov.rj.pcapacitacao.repository.AulaRepository;
import br.gov.rj.pcapacitacao.repository.BlocoPaginaAulaRepository;
import br.gov.rj.pcapacitacao.repository.PaginaAulaRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class PaginaAulaService {

    private final PaginaAulaRepository repository;
    private final BlocoPaginaAulaRepository blocoRepository;
    private final AulaRepository aulaRepository;
    private final PaginaAulaMapper mapper;
    private final BlocoPaginaAulaMapper blocoMapper;
    private final ArquivoService arquivoService;

    private static final Logger logger = LoggerFactory.getLogger(PaginaAulaService.class);

    @Cacheable(cacheNames = "pagina-aula", key = "#filtro")
    public PageableRespDto<PaginaAulaDto> pesquisar(PaginaAulaFiltroDto filtro) {

        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("idAula", filtro.getIdAula());
        parameters.appendLike("titulo", filtro.getTitulo() != null ? filtro.getTitulo().toUpperCase() : null);
        parameters.appendLike("descricao", filtro.getDescricao() != null ? filtro.getDescricao().toUpperCase() : null);
        if (Objects.nonNull(filtro.getPublicado())) {
            parameters.appendSimNao("publicado", filtro.getPublicado());
        }

        Integer count = mapper
                .toInteger(repository.findOneNative("paginaaula-paginado-count", parameters));

        PageableRespDto<PaginaAulaDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<PaginaAulaDto> itens = mapper
                .toMapNativePaginaAula(repository.findNative("paginaaula-paginado", parameters));

        pageMap.setContent(itens);
        return pageMap;
    }

    @Cacheable(cacheNames = "pagina-aula", key = "'aula-' + #idAula")
    public List<PaginaAulaRespDto> listarPorAula(Long idAula) throws RecursoNaoEncontradoException {
        aulaRepository.findById(idAula).orElseThrow(RecursoNaoEncontradoException::new);
        List<PaginaAulaEntity> paginas = repository.findAllByAulaIdOrderByOrdenacaoAsc(idAula);
        return mapper.toPaginaAulaRespDto(paginas);
    }

    /**
     * Lista resumida via query nativa — só campos necessários para a grid:
     * id, idAula, titulo, ordenacao, publicado, apresentarNoMenu.
     */
    @Cacheable(cacheNames = "pagina-aula", key = "'aula-lista-' + #idAula")
    public List<PaginaAulaListaDto> listarResumoPorAula(Long idAula) throws RecursoNaoEncontradoException {
        aulaRepository.findById(idAula).orElseThrow(RecursoNaoEncontradoException::new);

        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("idAula", idAula);
        return mapper.toMapNativePaginaAulaLista(
                repository.findNative("paginaaula-da-aula-list", parameters));
    }

    /**
     * Lista apenas as páginas PUBLICADAS de uma aula, com todos os seus blocos.
     * Endpoint usado pela tela do aluno (progresso) — não exige role administrativa.
     *
     * Observação: o filtro é feito apenas no nível da página. Blocos são devolvidos
     * integralmente porque, uma vez que o admin publica uma página, todos os
     * componentes (blocos) dela devem ser visíveis ao aluno.
     */
    @Cacheable(cacheNames = "pagina-aula", key = "'aula-publ-' + #idAula")
    public List<PaginaAulaRespDto> listarPublicadasPorAula(Long idAula) throws RecursoNaoEncontradoException {
        aulaRepository.findById(idAula).orElseThrow(RecursoNaoEncontradoException::new);
        List<PaginaAulaEntity> paginas = repository.findAllByAulaIdAndPublicadoOrderByOrdenacaoAsc(idAula, Boolean.TRUE);
        return mapper.toPaginaAulaRespDto(paginas);
    }

    @Cacheable(cacheNames = "pagina-aula", key = "#id")
    public PaginaAulaRespDto obter(Long id) throws RecursoNaoEncontradoException {
        PaginaAulaEntity entity = repository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        return mapper.toPaginaAulaRespDto(entity);
    }

    @CacheEvict(cacheNames = "pagina-aula", allEntries = true)
    public void deletar(Long id) throws RecursoNaoEncontradoException {
        PaginaAulaEntity entity = repository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        Long idAula = entity.getAula().getId();
        repository.delete(entity);
        reordenar(idAula);
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(cacheNames = "pagina-aula", allEntries = true)
    public PaginaAulaRespDto salvar(PaginaAulaReqDto dto) throws NegocioException, RecursoNaoEncontradoException {
        // precaução para envio deste campo ao salvar
        dto.setId(null);

        validarTituloExistente(dto);

        AulaEntity aula = aulaRepository.findById(dto.getIdAula())
                .orElseThrow(RecursoNaoEncontradoException::new);

        PaginaAulaEntity entity = mapper.toEntitySemBlocos(dto);
        entity.setAula(aula);

        List<BlocoPaginaAulaEntity> blocos = new ArrayList<>();
        if (dto.getBlocos() != null) {
            for (BlocoPaginaAulaReqDto blocoReqDto : dto.getBlocos()) {
                BlocoPaginaAulaEntity bloco = mapper.toEntity(blocoReqDto);
                bloco.setPaginaAula(entity);

                List<ArquivoEntity> arquivos = new ArrayList<>();
                if (blocoReqDto.getArquivos() != null) {
                    for (ArquivoReqDto arquivoReqDto : blocoReqDto.getArquivos()) {
                        try {
                            ArquivoEntity arquivoConfirmado = arquivoService.confirmaArquivoUpload(arquivoReqDto.getId());
                            arquivos.add(arquivoConfirmado);
                        } catch (Exception e) {
                            throw new NegocioException(MSG042);
                        }
                    }
                }

                bloco.setArquivos(arquivos);
                blocos.add(bloco);
            }
        }
        entity.setBlocos(blocos);

        if (dto.getOrdenacao() == null || dto.getOrdenacao() < 1) {
            dto.setOrdenacao(ultimaOrdemPorAula(dto.getIdAula()).intValue() + 1);
        }
        entity.setOrdenacao(dto.getOrdenacao());

        PaginaAulaEntity saved = repository.save(entity);

        List<PaginaAulaEntity> itens = repository.findAllByAulaIdOrderByOrdenacaoAsc(dto.getIdAula());
        realizarOrdenacao(saved, itens);

        return mapper.toPaginaAulaRespDto(saved);
    }

    private void validarTituloExistente(PaginaAulaReqDto dto) throws NegocioException {
        Optional<PaginaAulaEntity> existente = repository.findFirstByTituloEqualsIgnoreCaseAndAulaId(dto.getTitulo(), dto.getIdAula());
        if (existente.isPresent()) {
            throw new NegocioException(MessageKeyEnum.MSG044);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(cacheNames = "pagina-aula", allEntries = true)
    public PaginaAulaRespDto alterar(Long id, @Valid PaginaAulaReqDto reqDto) throws RecursoNaoEncontradoException, NegocioException {
        if (reqDto.getId() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        if (id.compareTo(reqDto.getId()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        PaginaAulaEntity entity = repository.findById(reqDto.getId()).orElseThrow(RecursoNaoEncontradoException::new);
        boolean ordemAlterada = reqDto.getOrdenacao().compareTo(entity.getOrdenacao()) != 0;

        validarTituloExistenteAlterar(reqDto, entity);

        if (reqDto.getIdAula() != null
                && (entity.getAula() == null || !reqDto.getIdAula().equals(entity.getAula().getId()))) {
            AulaEntity aula = aulaRepository.findById(reqDto.getIdAula())
                    .orElseThrow(RecursoNaoEncontradoException::new);
            entity.setAula(aula);
        }

        mapper.updateEntitySemBlocosFromDto(reqDto, entity);

        sincronizarBlocos(entity, reqDto.getBlocos());

        PaginaAulaEntity saved = repository.save(entity);

        if (ordemAlterada) {
            List<PaginaAulaEntity> itens = repository.findAllByAulaIdOrderByOrdenacaoAsc(saved.getAula().getId());
            realizarOrdenacao(saved, itens);
        }

        return mapper.toPaginaAulaRespDto(saved);
    }

    private void validarTituloExistenteAlterar(@Valid PaginaAulaReqDto reqDto, PaginaAulaEntity entity) throws NegocioException {
        if (!reqDto.getTitulo().equalsIgnoreCase(entity.getTitulo())) {
            Optional<PaginaAulaEntity> outro = repository.findFirstByTituloEqualsIgnoreCaseAndAulaIdAndIdNotIn(
                    reqDto.getTitulo()
                    , reqDto.getIdAula(),
                    Collections.singletonList(entity.getId()));

            if (outro.isPresent()) {
                throw new NegocioException(MessageKeyEnum.MSG044);
            }
        }
    }

    private void sincronizarBlocos(PaginaAulaEntity entity, List<BlocoPaginaAulaReqDto> blocosAtualizar) throws NegocioException {
        if (entity.getBlocos() == null) {
            entity.setBlocos(new ArrayList<>());
        }

        Map<Long, BlocoPaginaAulaEntity> blocosExistentes = entity.getBlocos().stream()
                .filter(b -> b.getId() != null)
                .collect(Collectors.toMap(BlocoPaginaAulaEntity::getId, b -> b));

        List<BlocoPaginaAulaEntity> blocosAtualizados = new ArrayList<>();

        if (blocosAtualizar != null) {
            for (BlocoPaginaAulaReqDto blocoDto : blocosAtualizar) {
                BlocoPaginaAulaEntity bloco;

                if (blocoDto.getId() != null && blocosExistentes.containsKey(blocoDto.getId())) {
                    bloco = blocosExistentes.get(blocoDto.getId());
                    blocoMapper.updateBlocoFromDto(blocoDto, bloco);
                } else {
                    bloco = mapper.toEntity(blocoDto);
                    bloco.setPaginaAula(entity);
                }

                if (bloco.getId() == null) {
                    sincronizaArquivosParaBlocoNovo(bloco, blocoDto.getArquivos());
                } else {
                    sincronizarArquivos(bloco, blocoDto.getArquivos());
                }

                blocosAtualizados.add(bloco);
            }
        }

        entity.getBlocos().clear();
        entity.getBlocos().addAll(blocosAtualizados);
    }

    private void sincronizarArquivos(BlocoPaginaAulaEntity bloco, List<ArquivoReqDto> arquivosDto) throws NegocioException {

        Map<Long, ArquivoEntity> arquivosExistentes = bloco.getArquivos().stream()
                .collect(Collectors.toMap(ArquivoEntity::getId, a -> a));

        List<ArquivoEntity> arquivosAtualizados = new ArrayList<>();
        Set<Long> idsMantidos = new HashSet<>();

        if (arquivosDto != null) {
            for (ArquivoReqDto arquivoDto : arquivosDto) {
                ArquivoEntity arquivo;

                if (arquivoDto.getId() != null && arquivosExistentes.containsKey(arquivoDto.getId())) {
                    arquivo = arquivosExistentes.get(arquivoDto.getId());
                    idsMantidos.add(arquivo.getId());
                } else {
                    try {
                        arquivo = arquivoService.confirmaArquivoUpload(arquivoDto.getId());
                        idsMantidos.add(arquivo.getId());
                    } catch (Exception e) {
                        throw new NegocioException(MSG042);
                    }
                }

                arquivosAtualizados.add(arquivo);
            }
        }

        for (ArquivoEntity arquivoAntigo : bloco.getArquivos()) {
            if (!idsMantidos.contains(arquivoAntigo.getId())) {
                try {
                    arquivoService.excluirArquivo(arquivoAntigo.getId());
                } catch (Exception e) {
                    logger.warn("Falha ao excluir arquivo de ID={} do bloco ID={}", arquivoAntigo.getId(), bloco.getId(), e);
                }
            }
        }

        bloco.getArquivos().clear();
        bloco.getArquivos().addAll(arquivosAtualizados);
    }

    private void sincronizaArquivosParaBlocoNovo(BlocoPaginaAulaEntity bloco, List<ArquivoReqDto> arquivosDto) {
        if (arquivosDto == null || arquivosDto.isEmpty()) {
            bloco.setArquivos(new ArrayList<>());
            return;
        }
        List<Long> idsArquivos = arquivosDto.stream().map(ArquivoReqDto::getId).toList();
        List<ArquivoEntity> arquivosConfirmados = arquivoService.confirmaArquivoUpload(idsArquivos);
        bloco.setArquivos(arquivosConfirmados);
    }

    @Transactional
    public void reordenar(Long idAula) {
        List<PaginaAulaEntity> itens = repository.findAllByAulaIdOrderByOrdenacaoAsc(idAula);
        int ordem = 1;
        for (PaginaAulaEntity item : itens) {
            item.setOrdenacao(ordem++);
        }
        repository.saveAll(itens);
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public List<PaginaAulaEntity> realizarOrdenacao(PaginaAulaEntity corrente, List<PaginaAulaEntity> itens) {
        List<PaginaAulaEntity> lista = new ArrayList<>(itens);

        int indiceAtual = -1;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId().equals(corrente.getId())) {
                indiceAtual = i;
                break;
            }
        }

        if (indiceAtual == -1) return lista;

        PaginaAulaEntity itemMovido = lista.remove(indiceAtual);

        int novoIndice = corrente.getOrdenacao().intValue() - 1;
        if (novoIndice <= 0) novoIndice = 0;
        if (novoIndice > lista.size() - 1) novoIndice = lista.size();

        lista.add(novoIndice, itemMovido);

        for (int i = 0; i < lista.size(); i++) {
            lista.get(i).setOrdenacao(i + 1);
        }

        repository.saveAll(lista);

        return lista;
    }

    public Long ultimaOrdemPorAula(Long idAula) {
        Optional<Integer> max = repository.maxOrdem(idAula);
        return max.map(Integer::longValue).orElse(0L);
    }

    public Long ultimaOrdemBloco(Long idPagina) {
        Optional<Integer> max = blocoRepository.maxOrdem(idPagina);
        return max.map(Integer::longValue).orElse(0L);
    }
}
