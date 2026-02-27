package br.gov.rj.pcapacitacao.service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaReqDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaRespDto;
import br.gov.rj.pcapacitacao.model.entity.CursoTipologiaEntity;
import br.gov.rj.pcapacitacao.model.entity.TipologiaTrilhaEntity;
import br.gov.rj.pcapacitacao.model.mapper.TipologiaCursoMapper;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.CursoTipologiaRepository;
import br.gov.rj.pcapacitacao.repository.TipologiaTrilhaRepository;
import br.gov.rj.pcapacitacao.repository.TrilhaAprendizagemRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@Data
public class TipologiaCursoService {
    TipologiaTrilhaRepository tipologiaRepository;
    CursoRepository cursoRepository;
    TrilhaAprendizagemRepository trilhaAprendizagemRepository;
    TipologiaCursoMapper mapper;
    CursoTipologiaRepository cursoTipologiaRepository;

    @Transactional
    @CacheEvict(cacheNames = "tipologia", allEntries = true)
    public TipologiaRespDto incluir(TipologiaReqDto tipologiaDto) throws NegocioException {
        if (tipologiaDto.getId() != null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        // Não permitir títulos repetidos
        List<TipologiaTrilhaEntity> lista = tipologiaRepository.findByTitulo(tipologiaDto.getTitulo());

        if (!lista.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG201);
        }

        Optional<Long> max = tipologiaRepository.maxOrdem();
        Long ultimaOrdem = max.isEmpty() ? 1 : max.get();

        TipologiaTrilhaEntity tipologiaTrilha = mapper.toEntity(tipologiaDto);
        tipologiaTrilha.setOrdenacao(ultimaOrdem + 1);

        tipologiaTrilha = tipologiaRepository.save(tipologiaTrilha);

        List<TipologiaTrilhaEntity> itens = tipologiaRepository.findAll(Sort.by(Sort.Direction.ASC, "ordenacao"));
        realizarOrdenacao(tipologiaTrilha, itens);

        return mapper.toDto(tipologiaTrilha);
    }

    @Transactional
    @CacheEvict(cacheNames = "tipologia", allEntries = true)
    public TipologiaRespDto alterar(Long id, TipologiaReqDto tipologiaDto) throws RecursoNaoEncontradoException, NegocioException {
        if (id.compareTo(tipologiaDto.getId()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        // Não permitir títulos repetidos
        List<TipologiaTrilhaEntity> lista = tipologiaRepository.findByTitulo(tipologiaDto.getTitulo());


        if (!lista.isEmpty()) {
            for (TipologiaTrilhaEntity tipologia : lista) {
                if (!tipologia.getId().equals(tipologiaDto.getId())) {
                    throw new NegocioException(MessageKeyEnum.MSG201);
                }
            }
        }

        TipologiaTrilhaEntity tipologia = tipologiaRepository.findById(tipologiaDto.getId()).orElseThrow(RecursoNaoEncontradoException::new);

        validaDespublicacaoTipologiaComCursosVinculados(tipologiaDto, tipologia);

        boolean ordemAlterada = tipologiaDto.getOrdenacao().compareTo(tipologia.getOrdenacao()) != 0;

        mapper.updateEntityFromDto(tipologia, tipologiaDto);

        tipologia = tipologiaRepository.save(tipologia);

        if (ordemAlterada) {
            List<TipologiaTrilhaEntity> itens = tipologiaRepository.findAll(Sort.by(Sort.Direction.ASC, "ordenacao"));
            realizarOrdenacao(tipologia, itens);
        }

        return mapper.toDto(tipologia);
    }

    private void validaDespublicacaoTipologiaComCursosVinculados(TipologiaReqDto tipologiaDto, TipologiaTrilhaEntity tipologia) throws NegocioException {
        //se estou despublicando uma tipologia, então verifica se temos cursos vincualados
        if (tipologia.getPublicado() == true && tipologiaDto.getPublicado() == false) {
            List<CursoTipologiaEntity> allByTipologiaId = cursoTipologiaRepository.findAllByTipologiaId(tipologia.getId());
            if (!allByTipologiaId.isEmpty()) {
                throw new NegocioException(MessageKeyEnum.MSG217);
            }
        }
    }

    @Transactional
    @CacheEvict(cacheNames = "tipologia", allEntries = true)
    public Boolean excluir(Long id) throws RecursoNaoEncontradoException, NegocioException {
        TipologiaTrilhaEntity tipologiaTrilha = tipologiaRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);

        long qtCurso = cursoRepository.obterQtdCursoByTipologia(tipologiaTrilha.getId());
        if (qtCurso > 0) {
            throw new NegocioException(MessageKeyEnum.MSG203);
        }

        long qtTrilha = trilhaAprendizagemRepository.obterQtdTrilhasByTipologia(tipologiaTrilha.getId());
        if (qtTrilha > 0) {
            throw new NegocioException(MessageKeyEnum.MSG204);
        }

        try {
            tipologiaRepository.delete(tipologiaTrilha);
            reordenar();
        } catch (Exception e) {
            throw new NegocioException(MessageKeyEnum.MSG041);
        }

        return Boolean.TRUE;
    }

    @Cacheable(cacheNames = "tipologia", key = "#filtro")
    public PageableRespDto<TipologiaRespDto> pesquisar(TipologiaFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();
        String titulo = filtro.getTitulo() == null ? null : filtro.getTitulo().toUpperCase();

        parameters.appendLike("titulo", titulo);

        if (filtro.getPublicado() != null && !filtro.getPublicado().equals("T")) {
            parameters.appendSimNao("publicado", filtro.getPublicado().equals("S"));
        }

        Integer count = mapper.toInteger(tipologiaRepository.findOneNative("tipologia-count", parameters));
        PageableRespDto<TipologiaRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());
        List<TipologiaRespDto> itens = mapper.toMapNativeTipologiaTrilha(tipologiaRepository.findNative("tipologia-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }

    public List<TipologiaItemListRespDto> listar() {
        return mapper.toMapNativeItemList(tipologiaRepository.findNative("tipologia-list", DynamicParameters.get()));
    }

    public Long ultimaOrdem() {
        Optional<Long> max = tipologiaRepository.maxOrdem();
        Long ultimaOrdem = max.isEmpty() ? 0 : max.get();
        return ultimaOrdem;
    }

    @Cacheable(cacheNames = "tipologia", key = "#id")
    public TipologiaRespDto obter(Long id) throws RecursoNaoEncontradoException {
        TipologiaTrilhaEntity tipologiaTrilha = tipologiaRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        return mapper.toDto(tipologiaTrilha);
    }

    @Transactional
    public void reordenar() {
        List<TipologiaTrilhaEntity> itens = tipologiaRepository.findAll(Sort.by(Sort.Direction.ASC, "ordenacao"));
        Long ordem = 1L;
        for (TipologiaTrilhaEntity item : itens) {
            item.setOrdenacao(ordem++);
        }
        tipologiaRepository.saveAll(itens);
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public List<TipologiaTrilhaEntity> realizarOrdenacao(TipologiaTrilhaEntity corrente, List<TipologiaTrilhaEntity> itens) {
        // 1. Criar uma cópia para evitar efeitos colaterais na lista original
        List<TipologiaTrilhaEntity> lista = new ArrayList<>(itens);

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
        TipologiaTrilhaEntity itemMovido = lista.remove(indiceAtual);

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

        tipologiaRepository.saveAll(lista);

        return lista;
    }
}
