package br.gov.rj.pcapacitacao.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizadoArquivoReqDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizadoTipologiaReqDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizadoTipologiaRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemReqDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.TipologiaTrilhaEntity;
import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizadoArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizadoTipologiaEntity;
import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizagemEntity;
import br.gov.rj.pcapacitacao.model.mapper.TipologiaCursoMapper;
import br.gov.rj.pcapacitacao.model.mapper.TrilhaAprendizagemMapper;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.TipologiaTrilhaRepository;
import br.gov.rj.pcapacitacao.repository.TrilhaAprendizagemArquivoRepository;
import br.gov.rj.pcapacitacao.repository.TrilhaAprendizagemRepository;
import br.gov.rj.pcapacitacao.repository.TrilhaAprendizagemTipologiaRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class TrilhaAprendizagemService {
    private TrilhaAprendizagemArquivoRepository trilhaAprendizagemArquivoRepository;
    private CursoService cursoService;
    private CursoRepository cursoRepository;
    private TrilhaAprendizagemRepository trilhaAprendizagemRepository;
    private ArquivoService arquivoService;
    private TrilhaAprendizagemMapper mapper;
    private TipologiaCursoMapper tipologiaMapper;
    private TipologiaTrilhaRepository tipologiaRepository;
    private TrilhaAprendizagemTipologiaRepository trilhaAprendizagemTipologiaRepository;
    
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

        //TODO
        // TrilhaAprendizagemEntity trilhaEntity = mapper.toEntity(trilhaDto);
        TrilhaAprendizagemEntity trilhaEntity = new TrilhaAprendizagemEntity();
        trilhaEntity.setTitulo(trilhaDto.getTitulo());
        trilhaEntity.setDescricao(trilhaDto.getDescricao());
        trilhaEntity.setPublicado(trilhaDto.getPublicado());
        trilhaEntity.setOrdenacao(trilhaDto.getOrdenacao());
        trilhaEntity.setImagem(arquivoService.confirmaArquivoUpload(trilhaDto.getIdImagem()));

        TrilhaAprendizadoArquivoEntity trilhaArquivo;

        List<TrilhaAprendizadoArquivoEntity> arquivos = new ArrayList<>();
        for (TrilhaAprendizadoArquivoReqDto item : trilhaDto.getArquivos()) {
            trilhaArquivo = new TrilhaAprendizadoArquivoEntity();
            trilhaArquivo.setTrilhaAprendizagem(trilhaEntity);
            trilhaArquivo.setArquivo(arquivoService.confirmaArquivoUpload(item.getIdArquivo()));
            arquivos.add(trilhaArquivo);
        }
        trilhaEntity.setArquivos(arquivos);

        TrilhaAprendizadoTipologiaEntity trilhaTipologia;
        TipologiaTrilhaEntity tipologiaEntity;
        trilhaEntity.setTipologias(new ArrayList<>());

        for (TrilhaAprendizadoTipologiaReqDto value : trilhaDto.getTipologias()) {
            tipologiaEntity = tipologiaRepository.findById(value.getIdTipologia()).get();
            trilhaTipologia = new  TrilhaAprendizadoTipologiaEntity();
            trilhaTipologia.setTrilhaAprendizagem(trilhaEntity);
            trilhaTipologia.setTipologia(tipologiaEntity);
            trilhaEntity.getTipologias().add(trilhaTipologia);
        }

        trilhaEntity = trilhaAprendizagemRepository.save(trilhaEntity);

        List<TrilhaAprendizagemEntity> itens = trilhaAprendizagemRepository.findAll(Sort.by(Sort.Direction.ASC, "ordenacao"));
        realizarOrdenacao(trilhaEntity, itens);

        return obter(trilhaEntity.getId());
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(cacheNames = "trilha-aprendizagem", allEntries = true)
    public TrilhaAprendizagemRespDto alterar(Long id, TrilhaAprendizagemReqDto trilhaDto) throws RecursoNaoEncontradoException, NegocioException, ApplicationException {
        if (id.compareTo(trilhaDto.getId()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        // Não permitir títulos repetidos
        List<TrilhaAprendizagemEntity> lista = trilhaAprendizagemRepository.findByTitulo(trilhaDto.getTitulo());

        if (!lista.isEmpty()) {
            for (TrilhaAprendizagemEntity trilha : lista) {
                if (!trilha.getId().equals(trilhaDto.getId())) {
                    throw new NegocioException(MessageKeyEnum.MSG202);
                }
            }
        }

        TrilhaAprendizagemEntity trilhaEntity = trilhaAprendizagemRepository.findById(trilhaDto.getId()).orElseThrow(RecursoNaoEncontradoException::new);

        boolean ordemAlterada = trilhaDto.getOrdenacao().compareTo(trilhaEntity.getOrdenacao()) != 0;

        trilhaEntity.setTitulo(trilhaDto.getTitulo());
        trilhaEntity.setDescricao(trilhaDto.getDescricao());
        trilhaEntity.setPublicado(trilhaDto.getPublicado());
        trilhaEntity.setOrdenacao(trilhaDto.getOrdenacao());

        if (trilhaEntity.getImagem().getId().compareTo(trilhaDto.getIdImagem()) != 0) {
            ArquivoEntity imagem = arquivoService.confirmaArquivoUpload(trilhaDto.getIdImagem());
            trilhaEntity.setImagem(imagem);
        }

        if (trilhaDto.getArquivos() != null) {
            TrilhaAprendizadoArquivoEntity trilhaArquivo;
            for (TrilhaAprendizadoArquivoReqDto arq : trilhaDto.getArquivos()) {
                // exclui arquivo
                if (arq.getAtivo().equals("N")) {
                    TrilhaAprendizadoArquivoEntity item = trilhaAprendizagemArquivoRepository.findById(arq.getId()).get();
                    trilhaEntity.getArquivos().remove(item);
                    trilhaAprendizagemArquivoRepository.deleteById(arq.getId());
                    arquivoService.remover(arq.getIdArquivo());
                }

                // inclui novo arquivo
                if (arq.getAtivo().equals("A")) {
                    trilhaArquivo = new TrilhaAprendizadoArquivoEntity();
                    trilhaArquivo.setTrilhaAprendizagem(trilhaEntity);
                    trilhaArquivo.setArquivo(arquivoService.confirmaArquivoUpload(arq.getIdArquivo()));
                    trilhaEntity.setArquivos(new ArrayList<>());
                    if (trilhaEntity.getArquivos() == null) {
                        trilhaEntity.setArquivos(new ArrayList<>());
                    }
                    trilhaEntity.getArquivos().add(trilhaArquivo);
                }
            }
        }

        TrilhaAprendizadoTipologiaEntity trilhaTipologia;
        TipologiaTrilhaEntity tipologiaEntity;

        for (TrilhaAprendizadoTipologiaReqDto trihaTipologia : trilhaDto.getTipologias()) {
            if (trihaTipologia.getAtivo().equals("N")) {
                TrilhaAprendizadoTipologiaEntity trilhaTipologiaEntity = trilhaAprendizagemTipologiaRepository.findById(trihaTipologia.getId()).get();
                trilhaEntity.getTipologias().remove(trilhaTipologiaEntity);
                trilhaAprendizagemTipologiaRepository.deleteById(trilhaTipologiaEntity.getId());
            }
            if (trihaTipologia.getAtivo().equals("A")) {
                if (trilhaEntity.getTipologias() == null) {
                    trilhaEntity.setTipologias(new ArrayList<>());
                }

                tipologiaEntity = tipologiaRepository.findById(trihaTipologia.getIdTipologia()).get();
                trilhaTipologia = new  TrilhaAprendizadoTipologiaEntity();
                trilhaTipologia.setTrilhaAprendizagem(trilhaEntity);
                trilhaTipologia.setTipologia(tipologiaEntity);
                trilhaEntity.getTipologias().add(trilhaTipologia);
            }
        }

        trilhaEntity = trilhaAprendizagemRepository.save(trilhaEntity);
        List<TrilhaAprendizadoTipologiaEntity> tipologias = trilhaEntity.getTipologias();

        if (tipologias == null || tipologias.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG213);
        }

        if (trilhaDto.getIdImagemExcluida() != null) {
            arquivoService.remover(trilhaDto.getIdImagemExcluida());
        }

        if (ordemAlterada) {
            List<TrilhaAprendizagemEntity> itens = trilhaAprendizagemRepository.findAll(Sort.by(Sort.Direction.ASC, "ordenacao"));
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
        } catch (Exception e) {
            throw new NegocioException(MessageKeyEnum.MSG041);
        }

        return Boolean.TRUE;
    }

    @Cacheable(cacheNames = "trilha-aprendizagem", key = "#filtro")
    public PageableRespDto<TrilhaAprendizagemItemRespDto> pesquisar(TrilhaAprendizagemFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();
        String titulo = filtro.getTitulo() == null ? null : filtro.getTitulo().toUpperCase();
        String descricao = filtro.getDescricao() == null ? null : filtro.getDescricao().toUpperCase();
        parameters.appendLike("titulo", titulo);
        parameters.appendLike("descricao", descricao);

        if (filtro.getPublicado() != null && !filtro.getPublicado().equals("T")) {
            parameters.appendSimNao("publicado", filtro.getPublicado().equals("S"));
        }

        Integer count = mapper.toInteger(trilhaAprendizagemRepository.findOneNative("trilha-paginado-count", parameters));

        PageableRespDto<TrilhaAprendizagemItemRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<TrilhaAprendizagemItemRespDto> itens = mapper.toMapNativeTrilha(trilhaAprendizagemRepository.findNative("trilha-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }

    @Cacheable(cacheNames = "trilha-aprendizagem", key = "#filtro")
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

    public Long ultimaOrdem() {
        Optional<Long> max = trilhaAprendizagemRepository.maxOrdem();
        return max.isEmpty() ? 0 : max.get();
    }

    @Transactional
    public void reordenar() {
        List<TrilhaAprendizagemEntity> itens = trilhaAprendizagemRepository.findAll(Sort.by(Sort.Direction.ASC, "ordenacao"));
        Long ordem = 1L;
        for (TrilhaAprendizagemEntity item : itens) {
            item.setOrdenacao(ordem++);
        }
        trilhaAprendizagemRepository.saveAll(itens);
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public List<TrilhaAprendizagemEntity> realizarOrdenacao(TrilhaAprendizagemEntity corrente, List<TrilhaAprendizagemEntity> itens) {
        // 1. Criar uma cópia para evitar efeitos colaterais na lista original
        List<TrilhaAprendizagemEntity> lista = new ArrayList<>(itens);

        // 2. Encontrar o índice atual do elemento com o ID especificado
        int indiceAtual = -1;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == corrente.getId()) {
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
            lista.get(i).setOrdenacao(Long.valueOf(i + 1));
        }

        trilhaAprendizagemRepository.saveAll(lista);

        return lista;
    }

    public TrilhaAprendizagemItemRespDto obterTrilhaSimples(Long id) {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("id", id);
        PageableRespDto<TrilhaAprendizagemItemRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, 1, 1, 1);

        List<TrilhaAprendizagemItemRespDto> itens = mapper.toTrilhaList(trilhaAprendizagemRepository.findNative("trilha-list-paginado", parameters));

        return itens.get(0);
    }

    public TrilhaAprendizagemRespDto obter1(Long id) throws RecursoNaoEncontradoException, NegocioException {
        TrilhaAprendizagemEntity trilha = trilhaAprendizagemRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        return mapper.toDto(trilha);
    }

    @Cacheable(cacheNames = "trilha-aprendizagem", key = "#id")
    public TrilhaAprendizagemRespDto obter(Long id) throws RecursoNaoEncontradoException, ApplicationException {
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

        for (TrilhaAprendizadoTipologiaRespDto tipo: dto.getTipologias()) {
            tipo.setCursos(cursoService.obterCursoPorTipologia(tipo.getTipologia().getId()));
        }

        return dto;
    }

    public List<TrilhaAprendizagemDto> listarTrilhas() {
        return trilhaAprendizagemRepository.listarTrilhaAprendizagem(null);
    }
    
    @Cacheable(cacheNames = "trilha-aprendizagem", key = "#idCurso")
    public List<TrilhaAprendizagemItemRespDto> obterTrilhaPorCurso(Long idCurso) {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("idCurso", idCurso);
        
        return mapper.toTrilhaList(trilhaAprendizagemRepository.findNative("trilha-curso", parameters));

    }
}
