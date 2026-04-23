package br.gov.rj.pcapacitacao.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvaliacaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvaliacaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvalicaoesFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.QuestaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.QuestaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.QuestaoSemRespostaRespDto;
import br.gov.rj.pcapacitacao.model.entity.AvaliacaoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.model.entity.QuestaoEntity;
import br.gov.rj.pcapacitacao.model.mapper.AvaliacaoMapper;
import br.gov.rj.pcapacitacao.model.mapper.QuestaoMapper;
import br.gov.rj.pcapacitacao.repository.AvaliacaoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class AvaliacaoService {
    private final QuestaoMapper questaoMapper;
    private AvaliacaoRepository repository;
    private ModuloRepository moduloRepository;
    private AvaliacaoMapper mapper;
    private CursoService cursoService;

    @Transactional
    public void realizarOrdenacao(AvaliacaoEntity entity) {
        realizarOrdenacao(entity, false);
    }

    @Transactional
    public void realizarOrdenacaoInclusao(AvaliacaoEntity entity) {
        realizarOrdenacao(entity, true);
    }

    private void realizarOrdenacao(AvaliacaoEntity entity, boolean posicionarAposEmpates) {
        List<AvaliacaoEntity> avaliacoes = repository.findAllByModuloIdOrderByOrdenacaoAsc(entity.getModulo().getId());
        avaliacoes.sort(Comparator
                .comparing(AvaliacaoEntity::getOrdenacao)
                .thenComparing(AvaliacaoEntity::getId));

        AvaliacaoEntity avaliacaoCorrente = null;
        for (AvaliacaoEntity avaliacao : avaliacoes) {
            if (entity.getId().equals(avaliacao.getId())) {
                avaliacaoCorrente = avaliacao;
                break;
            }
        }

        if (avaliacaoCorrente == null) {
            return;
        }

        avaliacoes.remove(avaliacaoCorrente);

        int novoIndice;
        if (posicionarAposEmpates) {
            novoIndice = 0;
            while (novoIndice < avaliacoes.size()
                    && avaliacoes.get(novoIndice).getOrdenacao() <= entity.getOrdenacao()) {
                novoIndice++;
            }
        } else {
            novoIndice = Math.max(0, entity.getOrdenacao() - 1);
            if (novoIndice > avaliacoes.size()) {
                novoIndice = avaliacoes.size();
            }
        }

        avaliacoes.add(novoIndice, avaliacaoCorrente);
        reordenar(avaliacoes);
    }

    @Transactional
    public void reordenar(Long idModulo) {
        List<AvaliacaoEntity> avaliacoes = repository.findAllByModuloIdOrderByOrdenacaoAsc(idModulo);
        avaliacoes.sort(Comparator
                .comparing(AvaliacaoEntity::getOrdenacao)
                .thenComparing(AvaliacaoEntity::getId));
        reordenar(avaliacoes);
    }

    private void reordenar(List<AvaliacaoEntity> avaliacoes) {
        int ordem = 1;
        for (AvaliacaoEntity avaliacao : avaliacoes) {
            avaliacao.setOrdenacao(ordem++);
        }
        repository.saveAll(avaliacoes);
    }

    @Transactional(rollbackFor = Exception.class)
    public AvaliacaoRespDto<QuestaoRespDto> incluir(AvaliacaoReqDto request) throws ApplicationException {
        removeIdsParaInclusaoNovaAvaliacao(request);
        validaAvaliacaoExisteMesmoNome(request);

        ModuloEntity moduloEntity = moduloRepository.findById(request.getIdModulo())
                .orElseThrow(RecursoNaoEncontradoException::new);

        AvaliacaoEntity entity = mapper.toEntity(request);
        entity.setModulo(moduloEntity);
        entity.getQuestoes().forEach(questao -> questao.setAvaliacao(entity));

        AvaliacaoEntity saved = repository.save(entity);
        realizarOrdenacaoInclusao(saved);

        return mapper.toDto(saved);
    }

    private void validaAvaliacaoExisteMesmoNome(AvaliacaoReqDto request) throws NegocioException {

        Optional<AvaliacaoEntity> firstByNomeIgnoreCase = repository.findFirstByNomeIgnoreCaseAndModuloId(request.getNome(), request.getIdModulo());
        if (firstByNomeIgnoreCase.isPresent()) {
            throw new NegocioException(MessageKeyEnum.MSG045);
        }
    }

    private static void removeIdsParaInclusaoNovaAvaliacao(AvaliacaoReqDto avaliacao) {
        avaliacao.setId(null);
        avaliacao.getQuestoes().forEach(questao -> questao.setId(null));
    }

    public PageableRespDto<AvaliacaoRespDto<QuestaoRespDto>> obterAvaliacoesModulo(Long idModulo, AvalicaoesFiltroDto filtro) throws RecursoNaoEncontradoException {
        moduloRepository.findById(idModulo).orElseThrow(RecursoNaoEncontradoException::new);
        Page<AvaliacaoEntity> modulos = repository.findAllByModuloIdOrderByOrdenacaoAsc(idModulo, getPageable(filtro.getPageNumber(), filtro.getPageSize()));
        List<AvaliacaoRespDto<QuestaoRespDto>> moduloResp = mapper.toDto(modulos.getContent());

        PageableRespDto<AvaliacaoRespDto<QuestaoRespDto>> response = PaginacaoUtils.toPageMap(DynamicParameters.get(), (int) modulos.getTotalElements(),
                filtro.getPageNumber(), modulos.getSize());

        response.setContent(moduloResp);

        return response;
    }

    private static PageRequest getPageable(Integer pageNumber, Integer pageSize) {
        if (pageNumber == null) {
            pageNumber = 0;
        }

        if (pageSize == null) {
            pageSize = 0;
        }

        if (pageNumber >= 1) {
            pageNumber = pageNumber - 1;
        }

        return PageRequest.of(pageNumber, pageSize);
    }

    public AvaliacaoRespDto<QuestaoRespDto> obter(Long id) throws RecursoNaoEncontradoException {
        AvaliacaoEntity avaliacao = repository.findById(id)
                .orElseThrow(RecursoNaoEncontradoException::new);

        return mapper.toDto(avaliacao);
    }

    public AvaliacaoRespDto<QuestaoSemRespostaRespDto> obterAvaliacoesSemResposta(Long id) throws RecursoNaoEncontradoException {
        AvaliacaoEntity avaliacao = repository.findById(id)
                .orElseThrow(RecursoNaoEncontradoException::new);

        return mapper.toDtoSemResposta(avaliacao);
    }

    @Transactional(rollbackFor = Exception.class)
    public void excluir(Long id) throws RecursoNaoEncontradoException, NegocioException {
        AvaliacaoEntity avaliacao = repository.findById(id)
                .orElseThrow(RecursoNaoEncontradoException::new);

        //se o curso da qual esta avaliação pertence tiver inscritos não permite a exclusão
        cursoService.validaCursoContemAlunosInscritos(avaliacao.getModulo().getCurso().getId(), MessageKeyEnum.MSG212);
        repository.delete(avaliacao);
        reordenar(avaliacao.getModulo().getId());
    }

    @Transactional(rollbackFor = Exception.class)
    public AvaliacaoRespDto<QuestaoRespDto> alterar(Long idAvaliacao, AvaliacaoReqDto request) throws ApplicationException {

        validarIdModuloIdAvaliacaoRequestPath(idAvaliacao, request);

        AvaliacaoEntity avaliacao = repository.findById(idAvaliacao)
                .orElseThrow(RecursoNaoEncontradoException::new);
        boolean ordemAlterada = request.getOrdenacao().compareTo(avaliacao.getOrdenacao()) != 0;

        validarTituloExistenteAlterarAvaliacao(request, avaliacao);

        mapper.updateEntityFromDto(avaliacao, request);
        atualizaRelacao(avaliacao, request.getQuestoes());

        repository.save(avaliacao);

        if (ordemAlterada) {
            realizarOrdenacao(avaliacao);
        }

        return mapper.toDto(avaliacao);
    }

    private void atualizaRelacao(AvaliacaoEntity entity,
                                 List<QuestaoReqDto> questoesAtualizar) {

        // Mapa dos conteúdos existentes
        Map<Long, QuestaoEntity> questoesExistentes = entity.getQuestoes().stream()
                .filter(c -> c.getId() != null)
                .collect(Collectors.toMap(QuestaoEntity::getId, c -> c));

        List<QuestaoEntity> atualizados = new ArrayList<>();

        if (questoesAtualizar != null) {

            for (QuestaoReqDto dto : questoesAtualizar) {

                QuestaoEntity questao =
                        dto.getId() != null && questoesExistentes.containsKey(dto.getId())
                                ? questoesExistentes.get(dto.getId())
                                : questaoMapper.toEntity(dto);

                // Atualiza entidade com os novos valores
                questaoMapper.updateEntityFromDto(questao, dto);
                questao.setAvaliacao(entity);

                atualizados.add(questao);
            }
        }

        // --- Atualiza relação final ---
        entity.getQuestoes().clear();
        entity.getQuestoes().addAll(atualizados);
    }

    private void validarIdModuloIdAvaliacaoRequestPath(Long idAvaliacao, AvaliacaoReqDto request) throws NegocioException {
        if (request.getIdModulo() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }
        if (request.getId() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }
        if (idAvaliacao.compareTo(request.getId()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }
    }

    private void validarTituloExistenteAlterarAvaliacao(AvaliacaoReqDto request, AvaliacaoEntity entity) throws NegocioException {
        if (!request.getNome().equalsIgnoreCase(entity.getNome())) {
            Optional<AvaliacaoEntity> avaliacaoEntityOptional = repository.findFirstByNomeEqualsIgnoreCaseAndIdNotIn(
                    request.getNome(),
                    Collections.singletonList(entity.getId()));

            if (avaliacaoEntityOptional.isPresent()) {
                throw new NegocioException(MessageKeyEnum.MSG045);
            }
        }
    }

}

