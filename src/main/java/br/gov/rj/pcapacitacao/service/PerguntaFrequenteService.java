package br.gov.rj.pcapacitacao.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteReqDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteRespDto;
import br.gov.rj.pcapacitacao.model.entity.PerguntaFrequenteEntity;
import br.gov.rj.pcapacitacao.model.mapper.PerguntaFrequenteMapper;
import br.gov.rj.pcapacitacao.repository.PerguntaFrequenteRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class PerguntaFrequenteService {
    private PerguntaFrequenteRepository perguntaFrequenteRepository;
    private PerguntaFrequenteMapper mapper;

    @Transactional
    public PerguntaFrequenteRespDto incluir(PerguntaFrequenteReqDto perguntaDto) throws NegocioException {
        if (perguntaDto.getId() != null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        // Não permitir perguntas repetidas
        List<PerguntaFrequenteEntity> lista = perguntaFrequenteRepository.findByPergunta(perguntaDto.getPergunta());

        if (!lista.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG043);
        }


        PerguntaFrequenteEntity pergunta = mapper.toEntity(perguntaDto);
        perguntaDto.setOrdem(perguntaDto.getOrdem());

        pergunta = perguntaFrequenteRepository.save(pergunta);

        List<PerguntaFrequenteEntity> itens = perguntaFrequenteRepository.findAll(Sort.by(Sort.Direction.ASC, "ordem"));
        realizarOrdenacao(pergunta, itens);

        return mapper.toDto(pergunta);
    }

    @Transactional
    public PerguntaFrequenteRespDto alterar(Long id, PerguntaFrequenteReqDto perguntaDto) throws NegocioException, RecursoNaoEncontradoException {
        if (id.compareTo(perguntaDto.getId()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        // Não permitir perguntas repetidas
        List<PerguntaFrequenteEntity> lista = perguntaFrequenteRepository.findByPergunta(perguntaDto.getPergunta());

        if (!lista.isEmpty()) {
            for (PerguntaFrequenteEntity pergunta : lista) {
                if (!pergunta.getId().equals(perguntaDto.getId())) {
                    throw new NegocioException(MessageKeyEnum.MSG043);
                }
            }
        }

        PerguntaFrequenteEntity pergunta = perguntaFrequenteRepository.findById(perguntaDto.getId()).orElseThrow(RecursoNaoEncontradoException::new);
        boolean ordemAlterada = perguntaDto.getOrdem().compareTo(pergunta.getOrdem()) != 0;

        mapper.updateEntityFromDto(pergunta, perguntaDto);

        pergunta = perguntaFrequenteRepository.save(pergunta);

        if (ordemAlterada) {
            List<PerguntaFrequenteEntity> itens = perguntaFrequenteRepository.findAll(Sort.by(Sort.Direction.ASC, "ordem"));
            realizarOrdenacao(pergunta, itens);
        }

        return mapper.toDto(pergunta);
    }

    @Transactional
    public Boolean excluir(Long id) throws RecursoNaoEncontradoException, NegocioException {
        PerguntaFrequenteEntity pergunta = perguntaFrequenteRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        try {
            perguntaFrequenteRepository.delete(pergunta);
            reordenar();
        } catch (Exception e) {
            throw new NegocioException(MessageKeyEnum.MSG041);
        }

        return Boolean.TRUE;
    }

    public PageableRespDto<PerguntaFrequenteRespDto> pesquisar(PerguntaFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();
        String pergunta = filtro.getPergunta() == null ? null : filtro.getPergunta().toUpperCase();
        parameters.appendLike("pergunta", pergunta);

        if (filtro.getPublicado() != null && !filtro.getPublicado().equals("T")) {
            parameters.appendSimNao("publicado", filtro.getPublicado().equals("S"));
        }

        Integer count = mapper.toInteger(perguntaFrequenteRepository.findOneNative("pergunta-frequente-paginado-count", parameters));

        PageableRespDto<PerguntaFrequenteRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<PerguntaFrequenteRespDto> itens = mapper.toMapNativePerguntaFrequente(perguntaFrequenteRepository.findNative("pergunta-frequente-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }

    public List<PerguntaFrequenteItemRespDto> listar() {
        return mapper.toMapNativePesquisaItemList(perguntaFrequenteRepository.findNative("pergunta-frequente-list", DynamicParameters.get()));
    }

    public Long ultimaOrdem() {
        Optional<Long> max = perguntaFrequenteRepository.maxOrdem();
        Long ultimaOrdem = max.isEmpty() ? 0 : max.get();
        return ultimaOrdem;
    }

    public PerguntaFrequenteRespDto obter(Long id) throws RecursoNaoEncontradoException, NegocioException {
        PerguntaFrequenteEntity pergunta = perguntaFrequenteRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        return mapper.toDto(pergunta);
    }

    @Transactional
    public void reordenar() {
        List<PerguntaFrequenteEntity> itens = perguntaFrequenteRepository.findAll(Sort.by(Sort.Direction.ASC, "ordem"));
        Long ordem = 1L;
        for (PerguntaFrequenteEntity item : itens) {
            item.setOrdem(ordem++);
        }
        perguntaFrequenteRepository.saveAll(itens);
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public List<PerguntaFrequenteEntity> realizarOrdenacao(PerguntaFrequenteEntity corrente, List<PerguntaFrequenteEntity> itens) {
        // 1. Criar uma cópia para evitar efeitos colaterais na lista original
        List<PerguntaFrequenteEntity> lista = new ArrayList<>(itens);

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
        PerguntaFrequenteEntity itemMovido = lista.remove(indiceAtual);

        // 4. Calcular o novo índice (ordem 1 = índice 0) com proteção de limites
        int novoIndice = corrente.getOrdem().intValue() - 1;
        if (novoIndice <= 0) novoIndice = 0;
        if (novoIndice > lista.size() - 1) novoIndice = lista.size();

        // 5. Inserir o item na nova posição
        lista.add(novoIndice, itemMovido);

        // 6. Renumerar a propriedade 'ordem' de todos os itens (1 a N)
        for (int i = 0; i < lista.size(); i++) {
            lista.get(i).setOrdem(Long.valueOf(i + 1));
        }

        perguntaFrequenteRepository.saveAll(lista);

        return lista;
    }
}
