package br.gov.rj.pcapacitacao.service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.*;
import br.gov.rj.pcapacitacao.model.entity.*;
import br.gov.rj.pcapacitacao.model.mapper.TrilhaAprendizagemMapper;
import br.gov.rj.pcapacitacao.repository.TipologiaTrilhaRepository;
import br.gov.rj.pcapacitacao.repository.TrilhaAprendizagemArquivoRepository;
import br.gov.rj.pcapacitacao.repository.TrilhaAprendizagemRepository;
import br.gov.rj.pcapacitacao.repository.TrilhaAprendizagemTipologiaRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class TrilhaAprendizagemService {
    private final TrilhaAprendizagemArquivoRepository trilhaAprendizagemArquivoRepository;
    private final CursoService cursoService;
    private final TrilhaAprendizagemRepository trilhaAprendizagemRepository;
    private final ArquivoService arquivoService;
    private final TrilhaAprendizagemMapper mapper;
    private final TipologiaTrilhaRepository tipologiaRepository;
    private final TrilhaAprendizagemTipologiaRepository trilhaAprendizagemTipologiaRepository;

    private static final String ORDENACAO = "ordenacao";

    @Transactional
    @CacheEvict(cacheNames = "trilha-aprendizagem", allEntries = true)
    public TrilhaAprendizagemRespDto incluir(TrilhaAprendizagemReqDto trilhaDto) throws ApplicationException {
        if (trilhaDto.getId() != null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        if (trilhaDto.getTipologias() == null || trilhaDto.getTipologias().isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG213);
        }

        // Não permitir títulos repetidos
        List<TrilhaAprendizagemEntity> lista = trilhaAprendizagemRepository.findByTitulo(trilhaDto.getTitulo());

        if (!lista.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG202);
        }

        //TODO TrilhaAprendizagemEntity trilhaEntity = mapper.toEntity(trilhaDto);
        TrilhaAprendizagemEntity trilhaEntity = new TrilhaAprendizagemEntity();
        trilhaEntity.setTitulo(trilhaDto.getTitulo());
        trilhaEntity.setDescricao(trilhaDto.getDescricao());
        trilhaEntity.setPublicado(trilhaDto.getPublicado());
        trilhaEntity.setOrdenacao(trilhaDto.getOrdenacao());
        trilhaEntity.setImagem(arquivoService.confirmaArquivoUpload(trilhaDto.getIdImagem()));

        atualizarArquivos(trilhaEntity, trilhaDto);
        atualizarTipologias(trilhaEntity, trilhaDto);

        trilhaEntity = trilhaAprendizagemRepository.save(trilhaEntity);

        List<TrilhaAprendizagemEntity> itens = trilhaAprendizagemRepository.findAll(Sort.by(Sort.Direction.ASC, ORDENACAO));
        realizarOrdenacao(trilhaEntity, itens);

        return obter(trilhaEntity.getId());
    }

    private void validarNomeUnico(String titulo, Long id) throws NegocioException {
        List<TrilhaAprendizagemEntity> lista = trilhaAprendizagemRepository.findByTitulo(titulo);

        if (!lista.isEmpty()) {
            for (TrilhaAprendizagemEntity trilha : lista) {
                if (!trilha.getId().equals(id)) {
                    throw new NegocioException(MessageKeyEnum.MSG202);
                }
            }
        }
    }

    private void atualizarArquivos(TrilhaAprendizagemEntity trilhaEntity, TrilhaAprendizagemReqDto trilhaDto) throws ApplicationException {
        TrilhaAprendizadoArquivoEntity trilhaArquivo;

        for (TrilhaAprendizadoArquivoReqDto arq : trilhaDto.getArquivos()) {
            // exclui arquivo
            if ("N".equals(arq.getAtivo())) {
                TrilhaAprendizadoArquivoEntity item = trilhaAprendizagemArquivoRepository.findById(arq.getId()).orElseThrow(RecursoNaoEncontradoException::new);
                trilhaEntity.getArquivos().remove(item);
                trilhaAprendizagemArquivoRepository.deleteById(arq.getId());
                arquivoService.remover(arq.getIdArquivo());
            }

            // inclui novo arquivo
            if ("A".equals(arq.getAtivo())) {
                trilhaArquivo = new TrilhaAprendizadoArquivoEntity();
                trilhaArquivo.setTrilhaAprendizagem(trilhaEntity);
                trilhaArquivo.setArquivo(arquivoService.confirmaArquivoUpload(arq.getIdArquivo()));
                if (trilhaEntity.getArquivos() == null) {
                    trilhaEntity.setArquivos(new ArrayList<>());
                }
                trilhaEntity.getArquivos().add(trilhaArquivo);
            }
        }
    }

    private void atualizarTipologias(TrilhaAprendizagemEntity trilhaEntity, TrilhaAprendizagemReqDto trilhaDto) throws ApplicationException {
        TrilhaAprendizadoTipologiaEntity trilhaTipologia;
        TipologiaTrilhaEntity tipologiaEntity;

        for (TrilhaAprendizadoTipologiaReqDto trihaTipologia : trilhaDto.getTipologias()) {
            if ("N".equals(trihaTipologia.getAtivo())) {
                TrilhaAprendizadoTipologiaEntity trilhaTipologiaEntity = trilhaAprendizagemTipologiaRepository.findById(trihaTipologia.getId()).orElseThrow(RecursoNaoEncontradoException::new);
                trilhaEntity.getTipologias().remove(trilhaTipologiaEntity);
                trilhaAprendizagemTipologiaRepository.deleteById(trilhaTipologiaEntity.getId());
            }
            if ("A".equals(trihaTipologia.getAtivo())) {
                if (trilhaEntity.getTipologias() == null) {
                    trilhaEntity.setTipologias(new ArrayList<>());
                }

                tipologiaEntity = tipologiaRepository.findById(trihaTipologia.getIdTipologia()).orElseThrow(RecursoNaoEncontradoException::new);
                trilhaTipologia = new TrilhaAprendizadoTipologiaEntity();
                trilhaTipologia.setTrilhaAprendizagem(trilhaEntity);
                trilhaTipologia.setTipologia(tipologiaEntity);
                trilhaEntity.getTipologias().add(trilhaTipologia);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(cacheNames = "trilha-aprendizagem", allEntries = true)
    public TrilhaAprendizagemRespDto alterar(Long id, TrilhaAprendizagemReqDto trilhaDto) throws ApplicationException {
        if (!Objects.equals(id, trilhaDto.getId())) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        // Não permitir títulos repetidos
        validarNomeUnico(trilhaDto.getTitulo(), trilhaDto.getId());

        TrilhaAprendizagemEntity trilhaEntity = trilhaAprendizagemRepository.findById(trilhaDto.getId()).orElseThrow(RecursoNaoEncontradoException::new);

        boolean ordemAlterada = trilhaDto.getOrdenacao().compareTo(trilhaEntity.getOrdenacao()) != 0;

        trilhaEntity.setTitulo(trilhaDto.getTitulo());
        trilhaEntity.setDescricao(trilhaDto.getDescricao());
        trilhaEntity.setPublicado(trilhaDto.getPublicado());
        trilhaEntity.setOrdenacao(trilhaDto.getOrdenacao());

        Long idImagemAtual = trilhaEntity.getImagem() == null ? null : trilhaEntity.getImagem().getId();

        if (!Objects.equals(idImagemAtual, trilhaDto.getIdImagem())) {
            ArquivoEntity imagem = arquivoService.confirmaArquivoUpload(trilhaDto.getIdImagem());
            trilhaEntity.setImagem(imagem);
        }

        if (trilhaDto.getArquivos() == null) {
            trilhaEntity.setArquivos(new ArrayList<>());
        }

        atualizarArquivos(trilhaEntity, trilhaDto);
        atualizarTipologias(trilhaEntity, trilhaDto);

        if (trilhaEntity.getTipologias() == null || trilhaEntity.getTipologias().isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG213);
        }

        trilhaEntity = trilhaAprendizagemRepository.save(trilhaEntity);

        if (trilhaDto.getIdImagemExcluida() != null) {
            arquivoService.remover(trilhaDto.getIdImagemExcluida());
        }

        if (ordemAlterada) {
            List<TrilhaAprendizagemEntity> itens = trilhaAprendizagemRepository.findAll(Sort.by(Sort.Direction.ASC, ORDENACAO));
            realizarOrdenacao(trilhaEntity, itens);
        }

        return obter(trilhaEntity.getId());
    }

    @Transactional
    @CacheEvict(cacheNames = "trilha-aprendizagem", allEntries = true)
    public Boolean excluir(Long id) throws RecursoNaoEncontradoException, NegocioException {
        TrilhaAprendizagemEntity trilha = trilhaAprendizagemRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);

        try {
            trilhaAprendizagemArquivoRepository.removerArquivos(id);
            trilhaAprendizagemTipologiaRepository.removerTipologias(id);
            trilhaAprendizagemRepository.delete(trilha);
            reordenar();
        } catch (Exception e) {
            throw new NegocioException(MessageKeyEnum.MSG041);
        }

        return Boolean.TRUE;
    }

    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "trilha-aprendizagem", key = "'pesquisar' + #filtro")
    public PageableRespDto<TrilhaAprendizagemItemRespDto> pesquisar(TrilhaAprendizagemFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();
        String titulo = filtro.getTitulo() == null ? null : filtro.getTitulo().toUpperCase();
        String descricao = filtro.getDescricao() == null ? null : filtro.getDescricao().toUpperCase();
        parameters.appendLike("titulo", titulo);
        parameters.appendLike("descricao", descricao);

        if (filtro.getPublicado() != null && !"T".equals(filtro.getPublicado())) {
            parameters.appendSimNao("publicado", "S".equals(filtro.getPublicado()));
        }

        Integer count = mapper.toInteger(trilhaAprendizagemRepository.findOneNative("trilha-paginado-count", parameters));

        PageableRespDto<TrilhaAprendizagemItemRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<TrilhaAprendizagemItemRespDto> itens = mapper.toMapNativeTrilha(trilhaAprendizagemRepository.findNative("trilha-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }

    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "trilha-aprendizagem", key = "'externo' + #filtro")
    public PageableRespDto<TrilhaAprendizagemItemRespDto> pesquisarExterno(TrilhaAprendizagemFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();
        String curso = filtro.getCurso() == null ? null : filtro.getCurso().toUpperCase();
        parameters.appendLike("curso", curso);
        String titulo = filtro.getTitulo() == null ? null : filtro.getTitulo().toUpperCase();
        parameters.appendLike("titulo", titulo);

        if (filtro.getCargaHoraria() != null) {
            if (filtro.getCargaHoraria().equals(-1)) {
                parameters.append("maximo", filtro.getCargaHoraria().equals(-1) ? "S" : null);
            } else {
                parameters.append("carga", filtro.getCargaHoraria());
            }
        }

        parameters.appendSimNao("publicado", Boolean.TRUE);

        Integer count = mapper.toInteger(trilhaAprendizagemRepository.findOneNative("trilha-list-count", parameters));

        PageableRespDto<TrilhaAprendizagemItemRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<TrilhaAprendizagemItemRespDto> itens = mapper.toTrilhaList(trilhaAprendizagemRepository.findNative("trilha-list-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }

    @Transactional(readOnly = true)
    public Long ultimaOrdem() {
        return trilhaAprendizagemRepository.maxOrdem().orElse(0L);
    }

    private void reordenar() {
        List<TrilhaAprendizagemEntity> itens = trilhaAprendizagemRepository.findAll(Sort.by(Sort.Direction.ASC, ORDENACAO));
        Long ordem = 1L;
        for (TrilhaAprendizagemEntity item : itens) {
            item.setOrdenacao(ordem++);
        }
        trilhaAprendizagemRepository.saveAll(itens);
    }


    private List<TrilhaAprendizagemEntity> realizarOrdenacao(TrilhaAprendizagemEntity corrente, List<TrilhaAprendizagemEntity> itens) {
        // 1. Criar uma cópia para evitar efeitos colaterais na lista original
        List<TrilhaAprendizagemEntity> lista = new ArrayList<>(itens);

        // 2. Encontrar o índice atual do elemento com o ID especificado
        int indiceAtual = -1;
        for (int i = 0; i < lista.size(); i++) {
            if (Objects.equals(lista.get(i).getId(), corrente.getId())) {
                indiceAtual = i;
                break;
            }
        }

        // Se o ID não for encontrado, retorna a lista como está
        if (indiceAtual == -1) return lista;

        // 3. Remover o item da posição atual
        TrilhaAprendizagemEntity itemMovido = lista.remove(indiceAtual);

        // 4. Calcular o novo índice (ordem 1 = índice 0) com proteção de limites
        int novoIndice = corrente.getOrdenacao().intValue() - 1;
        if (novoIndice <= 0) novoIndice = 0;
        if (novoIndice > lista.size() - 1) novoIndice = lista.size();

        // 5. Inserir o item na nova posição
        lista.add(novoIndice, itemMovido);

        // 6. Renumerar a propriedade 'ordem' de todos os itens (1 a N)
        for (int i = 0; i < lista.size(); i++) {
            lista.get(i).setOrdenacao(i + 1L);
        }

        trilhaAprendizagemRepository.saveAll(lista);

        return lista;
    }

    @Transactional(readOnly = true)
    public TrilhaAprendizagemItemRespDto obterTrilhaSimples(Long id) throws RecursoNaoEncontradoException {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("id", id);
        parameters.append("rowStart", 0);
        parameters.append("rowEnd", 10);

        List<TrilhaAprendizagemItemRespDto> itens = mapper.toTrilhaList(
                trilhaAprendizagemRepository.findNative("trilha-list-paginado", parameters)
        );

        if (itens.isEmpty()) {
            throw new RecursoNaoEncontradoException();
        }

        return itens.get(0);
    }

    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "trilha-aprendizagem", key = "'obter:' + #id")
    public TrilhaAprendizagemRespDto obter(Long id) throws ApplicationException {
        TrilhaAprendizagemEntity trilha = trilhaAprendizagemRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        TrilhaAprendizagemRespDto dto = new TrilhaAprendizagemRespDto();
        dto.setId(trilha.getId());
        dto.setTitulo(trilha.getTitulo());
        dto.setDescricao(trilha.getDescricao());
        dto.setOrdenacao(trilha.getOrdenacao());
        dto.setPublicado(trilha.getPublicado());
        dto.setImagem(arquivoService.obterArquivo(trilha.getImagem().getId()));
        List<TrilhaAprendizadoArquivoEntity> arquivos = trilha.getArquivos();
        dto.setArquivos(mapper.toArquivosDto(arquivos));
        List<TrilhaAprendizadoTipologiaEntity> tipologias = trilha.getTipologias();
        dto.setTipologias(mapper.toDto(tipologias));

        for (TrilhaAprendizadoTipologiaRespDto tipo : dto.getTipologias()) {
            tipo.setCursos(cursoService.obterCursoPorTipologia(tipo.getTipologia().getId()));
        }

        return dto;
    }

    @Transactional(readOnly = true)
    public List<TrilhaAprendizagemDto> listarTrilhas() {
        return trilhaAprendizagemRepository.listarTrilhaAprendizagem(null);
    }

    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "trilha-aprendizagem", key = "'curso:' + #idCurso")
    public List<TrilhaAprendizagemItemRespDto> obterTrilhaPorCurso(Long idCurso) {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("idCurso", idCurso);

        return mapper.toTrilhaList(trilhaAprendizagemRepository.findNative("trilha-curso", parameters));

    }
}
