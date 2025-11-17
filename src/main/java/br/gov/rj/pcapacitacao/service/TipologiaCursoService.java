package br.gov.rj.pcapacitacao.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.TrilhaAprendizagemRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaReqDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaRespDto;
import br.gov.rj.pcapacitacao.model.entity.TipologiaTrilhaEntity;
import br.gov.rj.pcapacitacao.model.mapper.TipologiaCursoMapper;
import br.gov.rj.pcapacitacao.repository.TipologiaTrilhaRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class TipologiaCursoService {
    TipologiaTrilhaRepository tipologiaRepository;
    CursoRepository cursoRepository;
    TrilhaAprendizagemRepository trilhaAprendizagemRepository;
    TipologiaCursoMapper mapper;

    @Transactional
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
        Long ultimaOrdem = max.isEmpty() ? null : max.get();
        LocalDateTime dataAtual = LocalDateTime.now();
        TipologiaTrilhaEntity tipologiaTrilha = mapper.toEntity(tipologiaDto);

        tipologiaTrilha.setDataAtualizacao(dataAtual);
        tipologiaTrilha.setDataCriacao(dataAtual);

        tipologiaTrilha = tipologiaRepository.save(tipologiaTrilha);

        if (ultimaOrdem != null && ultimaOrdem.longValue() != tipologiaTrilha.getOrdenacao().longValue()) {
            realizarOrdenacao(tipologiaTrilha);
        }

        return mapper.toDto(tipologiaTrilha);
    }

    @Transactional
    public TipologiaRespDto alterar(Long id, TipologiaReqDto tipologiaDto) throws NegocioException {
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

        TipologiaTrilhaEntity tipologia = tipologiaRepository.findById(tipologiaDto.getId()).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        boolean ordemAlterada = tipologiaDto.getOrdenacao().compareTo(tipologia.getOrdenacao()) != 0;

        mapper.updateEntityFromDto(tipologia, tipologiaDto);

        tipologia.setDataAtualizacao(LocalDateTime.now());

        tipologia = tipologiaRepository.save(tipologia);

        if (ordemAlterada) {
            realizarOrdenacao(tipologia);
        }

        return mapper.toDto(tipologia);
    }

    @Transactional
    public Boolean excluir(Long id) throws NegocioException {
        TipologiaTrilhaEntity tipologiaTrilha = tipologiaRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));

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
        } catch (Exception e) {
            throw new NegocioException(MessageKeyEnum.MSG041);
        }

        return Boolean.TRUE;
    }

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

    public TipologiaRespDto obter(Long id) throws NegocioException {
        TipologiaTrilhaEntity tipologiaTrilha = tipologiaRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        return mapper.toDto(tipologiaTrilha);
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public void realizarOrdenacao(TipologiaTrilhaEntity entity) {
        Long ordem = 1L;
        for (TipologiaTrilhaEntity ordemAtual : tipologiaRepository.findAll(Sort.by("ordenacao"))) {
            if (entity.getId().equals(ordemAtual.getId())) {
                continue;
            }
            if (entity.getOrdenacao().equals(ordem)) {
                ordem++;
            }
            if (!ordemAtual.getOrdenacao().equals(ordem)) {
                ordemAtual.setOrdenacao(ordem);
                tipologiaRepository.save(ordemAtual);
            }
            ordem++;
        }
    }
}
