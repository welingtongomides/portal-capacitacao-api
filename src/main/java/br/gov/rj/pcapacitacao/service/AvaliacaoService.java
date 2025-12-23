package br.gov.rj.pcapacitacao.service;

import java.util.ArrayList;
import java.util.Collections;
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
    private AvaliacaoRepository avaliacaoRepository;
    private ModuloRepository moduloRepository;
    private AvaliacaoMapper mapper;
    private CursoService cursoService;

    @Transactional(rollbackFor = Exception.class)
    public AvaliacaoRespDto incluir(AvaliacaoReqDto request) throws ApplicationException {
        removeIdsParaInclusaoNovaAvaliacao(request);
        validaAvaliacaoExisteMesmoNome(request);

        ModuloEntity moduloEntity = moduloRepository.findById(request.getIdModulo())
                .orElseThrow(RecursoNaoEncontradoException::new);

        AvaliacaoEntity avaliacao = mapper.toEntity(request);
        avaliacao.setModulo(moduloEntity);
        avaliacao.getQuestoes().forEach(questao -> questao.setAvaliacao(avaliacao));

        AvaliacaoEntity saved = avaliacaoRepository.save(avaliacao);

        return mapper.toDto(saved);
    }

    private void validaAvaliacaoExisteMesmoNome(AvaliacaoReqDto request) throws NegocioException {

        Optional<AvaliacaoEntity> firstByNomeIgnoreCase = avaliacaoRepository.findFirstByNomeIgnoreCase(request.getNome());
        if (firstByNomeIgnoreCase.isPresent()) {
            throw new NegocioException(MessageKeyEnum.MSG045);
        }
    }

    private static void removeIdsParaInclusaoNovaAvaliacao(AvaliacaoReqDto avaliacao) {
        avaliacao.setId(null);
        avaliacao.getQuestoes().forEach(questao -> questao.setId(null));
    }

    public PageableRespDto<AvaliacaoRespDto> obterAvaliacoesModulo(Long idModulo, AvalicaoesFiltroDto filtro) throws RecursoNaoEncontradoException {
        moduloRepository.findById(idModulo).orElseThrow(RecursoNaoEncontradoException::new);
        Page<AvaliacaoEntity> modulos = avaliacaoRepository.findAllByModuloId(idModulo, getPageable(filtro.getPageNumber(), filtro.getPageSize()));
        List<AvaliacaoRespDto> moduloResp = mapper.toDto(modulos.getContent());

        PageableRespDto<AvaliacaoRespDto> response = PaginacaoUtils.toPageMap(DynamicParameters.get(), (int) modulos.getTotalElements(),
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

    public AvaliacaoRespDto obter(Long id) throws RecursoNaoEncontradoException {
        AvaliacaoEntity avaliacao = avaliacaoRepository.findById(id)
                .orElseThrow(RecursoNaoEncontradoException::new);

        return mapper.toDto(avaliacao);
    }

    @Transactional(rollbackFor = Exception.class)
    public void excluir(Long id) throws RecursoNaoEncontradoException, NegocioException {
        AvaliacaoEntity avaliacao = avaliacaoRepository.findById(id)
                .orElseThrow(RecursoNaoEncontradoException::new);

        //se o curso da qual esta avaliação pertence tiver inscritos não permite a exclusão
        cursoService.validaCursoContemAlunosInscritos(avaliacao.getModulo().getCurso().getId(), MessageKeyEnum.MSG212);
        avaliacaoRepository.delete(avaliacao);
    }

    @Transactional(rollbackFor = Exception.class)
    public AvaliacaoRespDto alterar(Long idAvaliacao, AvaliacaoReqDto request) throws ApplicationException {

        validarIdModuloIdAvaliacaoRequestPath(idAvaliacao, request);

        AvaliacaoEntity avaliacao = avaliacaoRepository.findById(idAvaliacao)
                .orElseThrow(RecursoNaoEncontradoException::new);

        validarTituloExistenteAlterarAvaliacao(request, avaliacao);

        mapper.updateEntityFromDto(avaliacao, request);
        atualizaRelacao(avaliacao, request.getQuestoes());

        avaliacaoRepository.save(avaliacao);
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
            Optional<AvaliacaoEntity> avaliacaoEntityOptional = avaliacaoRepository.findFirstByNomeEqualsIgnoreCaseAndIdNotIn(
                    request.getNome(),
                    Collections.singletonList(entity.getId()));

            if (avaliacaoEntityOptional.isPresent()) {
                throw new NegocioException(MessageKeyEnum.MSG045);
            }
        }
    }

}

