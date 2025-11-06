package br.gov.rj.pcapacitacao.service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteReqDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteRespDto;
import br.gov.rj.pcapacitacao.model.entity.PerguntaFrequenteEntity;
import br.gov.rj.pcapacitacao.model.mapper.PerguntaFrequenteMapper;
import br.gov.rj.pcapacitacao.repository.PerguntaFrequenteRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@Data
public class PerguntaFrequenteService {
    @Autowired
    PerguntaFrequenteRepository perguntaFrequenteRepository;

    private PerguntaFrequenteMapper mapper;

    @Transactional
    public Boolean incluirPergunta(PerguntaFrequenteReqDto perguntaDto) throws NegocioException {
        // Não permitir perguntas repetidas
        List<PerguntaFrequenteEntity> lista = perguntaFrequenteRepository.findByPergunta(perguntaDto.getPergunta());

        if (!lista.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG043);
        }

        Optional<Long> max = perguntaFrequenteRepository.maxOrdem();
        Long ultimaOrdem = max.isEmpty() ? null : max.get();

        PerguntaFrequenteEntity pergunta = new PerguntaFrequenteEntity();
        pergunta.setPergunta(perguntaDto.getPergunta());
        pergunta.setResposta(perguntaDto.getResposta());
        pergunta.setPublicado(perguntaDto.getPublicado());
        pergunta.setOrdem(perguntaDto.getOrdem());
        pergunta.setDataAtualizacao(LocalDateTime.now());
        pergunta.setDataCriacao(LocalDateTime.now());

        perguntaFrequenteRepository.save(pergunta);

        if (ultimaOrdem != null && ultimaOrdem.longValue() != pergunta.getOrdem().longValue()) {
            realizarOrdenacao(pergunta);
        }

        return Boolean.TRUE;
    }

    @Transactional
    public Boolean alterarPergunta(PerguntaFrequenteReqDto perguntaDto) throws NegocioException {
        // Não permitir perguntas repetidas
        List<PerguntaFrequenteEntity> lista = perguntaFrequenteRepository.findByPergunta(perguntaDto.getPergunta());

        if (!lista.isEmpty()) {
            for (PerguntaFrequenteEntity pergunta : lista) {
                if (!pergunta.getIdPerguntaFrequente().equals(perguntaDto.getIdPerguntaFrequente())) {
                    throw new NegocioException(MessageKeyEnum.MSG043);
                }
            }
        }

        PerguntaFrequenteEntity pergunta = perguntaFrequenteRepository.findById(perguntaDto.getIdPerguntaFrequente()).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));

        boolean ordemAlterada = perguntaDto.getOrdem().compareTo(pergunta.getOrdem()) != 0;

        pergunta.setPergunta(perguntaDto.getPergunta());
        pergunta.setResposta(perguntaDto.getResposta());
        pergunta.setOrdem(perguntaDto.getOrdem());
        pergunta.setDataAtualizacao(LocalDateTime.now());
        pergunta.setPublicado(perguntaDto.getPublicado());

        pergunta = perguntaFrequenteRepository.save(pergunta);

        if (ordemAlterada) {
            realizarOrdenacao(pergunta);
        }

        return Boolean.TRUE;
    }

    @Transactional
    public Boolean excluirPergunta(Long id) throws NegocioException {
        PerguntaFrequenteEntity pergunta = perguntaFrequenteRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        try {
        perguntaFrequenteRepository.delete(pergunta);
        } catch (Exception e) {
            throw new NegocioException(MessageKeyEnum.MSG041);
        }

        return Boolean.TRUE;
    }

    public PageableRespDto<PerguntaFrequenteRespDto> pesquisarPerguntas(PerguntaFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();
        String pergunta = filtro.getPergunta() == null ? null : filtro.getPergunta().toUpperCase();
        parameters.appendLike("pergunta", pergunta);
        parameters.appendSimNao("publicado", filtro.getPublicado());

        Integer count = mapper.toInteger(perguntaFrequenteRepository.findOneNative("pergunta-frequente-paginado-count", parameters));

        PageableRespDto<PerguntaFrequenteRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<PerguntaFrequenteRespDto> itens = mapper.toMapNativePerguntaFrequente(perguntaFrequenteRepository.findNative("pergunta-frequente-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }

    public Long obterTotalPerguntas() {
        Optional<Long> max = perguntaFrequenteRepository.maxOrdem();
        Long ultimaOrdem = max.isEmpty() ? 0 : max.get();
        return ultimaOrdem;
    }

    public PerguntaFrequenteRespDto obterPergunta(Long id) throws NegocioException {
        PerguntaFrequenteEntity pergunta = perguntaFrequenteRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        return mapper.toDto(pergunta);
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public void realizarOrdenacao(PerguntaFrequenteEntity entity) {
        Long ordem = 1L;
        for (PerguntaFrequenteEntity ordemAtual : perguntaFrequenteRepository.findAll(Sort.by("ordem"))) {
            if (entity.getIdPerguntaFrequente().equals(ordemAtual.getIdPerguntaFrequente())) {
                continue;
            }
            if (entity.getOrdem().equals(ordem)) {
                ordem++;
            }
            if (!ordemAtual.getOrdem().equals(ordem)) {
                ordemAtual.setOrdem(ordem);
                perguntaFrequenteRepository.save(ordemAtual);
            }
            ordem++;
        }
    }
}
