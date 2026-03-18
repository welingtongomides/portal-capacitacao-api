package br.gov.rj.pcapacitacao.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.comentario.ComentarioNotaReqDto;
import br.gov.rj.pcapacitacao.model.dto.comentario.ComentarioReqDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoItemTrilhaRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoReqDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoTipologiaRespDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoContaEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoTipologiaEntity;
import br.gov.rj.pcapacitacao.model.entity.FeedbackCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.FeedbackNotaEntity;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.model.entity.TipologiaTrilhaEntity;
import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoNotaAvaliacaoEnum;
import br.gov.rj.pcapacitacao.model.mapper.CursoMapper;
import br.gov.rj.pcapacitacao.model.mapper.CursoTrilhaMapper;
import br.gov.rj.pcapacitacao.repository.AulaRepository;
import br.gov.rj.pcapacitacao.repository.AvaliacaoRepository;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import br.gov.rj.pcapacitacao.repository.CursoContaRepository;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.FeedbackCursoRepository;
import br.gov.rj.pcapacitacao.repository.FeedbackNotaRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import br.gov.rj.pcapacitacao.repository.TipologiaTrilhaRepository;
import br.gov.rj.pcapacitacao.repository.TurmaRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class CursoService {
    private final TurmaRepository turmaRepository;
    private final InscricaoCursoRepository inscricaoCursoRepository;
    private final ModuloRepository moduloRepository;
    private final AulaRepository aulaRepository;
    private final AvaliacaoRepository avaliacaoRepository;
    private final CursoContaRepository cursoContaRepository;
    private CursoRepository cursoRepository;
    private ContaRepository contaRepository;
    private TipologiaTrilhaRepository tipologiaTrilhaRepository;
    private CursoMapper mapper;
    private ArquivoService arquivoService;
    private CursoTrilhaMapper mapperCursoTrilha;
    private final UsuarioSessaoService usuarioSessaoService;
    private final FeedbackCursoRepository feedbackCursoRepository;
    private final FeedbackNotaRepository feedbackNotaRepository;

    public List<CursoTipologiaRespDto> obterCursoPorTipologia(Long id) {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("id", id);
        return mapper.toCursoTipologiaList(cursoRepository.findNative("cursos-tipologia-list", parameters));
    }

    public List<CursoItemTrilhaRespDto> obterCursoPorTrilha(Long id) throws ApplicationException {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("trilha", id);

        UsuarioSessaoDto usuario = usuarioSessaoService.obterUsuario();
        if (usuario != null) {
            if (usuario.isAluno()) {
                parameters.append("idConta", usuarioSessaoService.obterUsuario().getIdConta());
            }
        }

        List<CursoItemTrilhaRespDto> itens = mapperCursoTrilha.toMapItemList(cursoRepository.findNative("cursos-trilha-list", parameters));
        return itens;
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(cacheNames = "cursos", allEntries = true)
    public CursoRespDto incluir(@Valid CursoReqDto request) throws ApplicationException {
        //precaução para envio deste campo ao salvar
        request.setId(null);

        validacoesRequestCurso(request, null);

        ArquivoEntity arquivoEntity = arquivoService.confirmaArquivoUpload(request.getIdArquivoImagemCapa());
        CursoEntity entity = mapper.toEntity(request);
        entity.setArquivoImagemCapa(arquivoEntity);

        vinculaTipologias(request, entity);
        vinculaCursoAContaLogadaNaSessao(entity);
        vinculaMantenedoresCurso(request, entity);
        CursoEntity saved = cursoRepository.save(entity);

        return mapper.toDto(saved);
    }

    private void validacoesRequestCurso(@Valid CursoReqDto request, Long idCurso) throws NegocioException {
        validarTransicaoCursoParaEncerrado(request, idCurso);

        // Se não está tentando publicar, não há o que validar
        if (!Boolean.TRUE.equals(request.getPublicado())) {
            return;
        }

        // Incluir -> não permite criar um curso publicado pois um curso publicado precisa ter pelo menos um modulo com aula
        if (idCurso == null) {
            throw new NegocioException(MessageKeyEnum.MSG064);
        }

        // Alterar -> só permite publicar se houver módulo com aula
        List<ModuloEntity> modulos = moduloRepository.buscarModulosPublicados(idCurso);
        if (modulos.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG064);
        }

    }

    private void validarTransicaoCursoParaEncerrado(@Valid CursoReqDto request, Long idCurso) throws NegocioException {
        if (idCurso == null || request.getStatusCurso() != StatusCursoEnum.ENCERRADO) {
            return;
        }

        CursoEntity cursoAtual = cursoRepository.findById(idCurso).orElseThrow(NegocioException::new);
        if (cursoAtual.getStatusCurso() == StatusCursoEnum.ENCERRADO) {
            return;
        }

        boolean possuiTurmasComInscricaoAberta = turmaRepository.findAllByCursoId(idCurso).stream()
                .map(TurmaEntity::getStatusInscricaoTurma)
                .anyMatch(status -> status == StatusTurmaEnum.ABERTO || status == StatusTurmaEnum.EM_BREVE);

        if (possuiTurmasComInscricaoAberta) {
            throw new NegocioException(MessageKeyEnum.MSG221);
        }
    }


    private void vinculaMantenedoresCurso(CursoReqDto request, CursoEntity entity) throws ApplicationException {

        if (request.getMantenedores() != null) {
            List<ContaEntity> contas = contaRepository.findAllById(request.getMantenedores());
            List<CursoContaEntity> contasMantenedoras = contas.stream().map(contaEntity -> {
                CursoContaEntity cursoContaEntity = new CursoContaEntity();
                cursoContaEntity.setDataCriacao(LocalDateTime.now());
                cursoContaEntity.setConta(contaEntity);
                cursoContaEntity.setCurso(entity);
                return cursoContaEntity;
            }).toList();

            entity.getMantenedores().addAll(contasMantenedoras);
        }
    }


    private void vinculaCursoAContaLogadaNaSessao(CursoEntity entity) throws ApplicationException {
        //vincula o curso a conta logada na sessão
        UsuarioSessaoDto usuarioSessao = usuarioSessaoService.obterUsuario();
        if (usuarioSessao.getIdConta() == null) {
            throw new NegocioException(MessageKeyEnum.MSG061);
        }
        ContaEntity conta = contaRepository.findById(usuarioSessao.getIdConta()).orElseThrow(() -> new NegocioException(MessageKeyEnum.MSG061));
        entity.setIdContaCriador(conta.getId());
    }

    private void vinculaTipologias(CursoReqDto request, CursoEntity entity) {
        List<CursoTipologiaEntity> tipologias = request.getTipologias().stream()
                .map(idTipologia -> tipologiaTrilhaRepository.findById(idTipologia)
                        .map(tipologia -> {
                            CursoTipologiaEntity t = new CursoTipologiaEntity();
                            t.setCurso(entity);
                            t.setTipologia(tipologia);
                            return t;
                        })
                        .orElse(null))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        entity.setTipologias(tipologias);
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(cacheNames = "cursos", allEntries = true)
    public CursoRespDto alterar(Long id, @Valid CursoReqDto request) throws ApplicationException {

        if (request.getId() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        if (id.compareTo(request.getId()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        CursoEntity entity = cursoRepository.findById(request.getId()).orElseThrow(RecursoNaoEncontradoException::new);

        validacoesRequestCurso(request, entity.getId());

        Long idArquivoOriginal = entity.getArquivoImagemCapa().getId();

        //se trocou o arquivo, então atribui o novo e exclui o original.
        if (!idArquivoOriginal.equals(request.getIdArquivoImagemCapa())) {
            ArquivoEntity arquivoRespDto = arquivoService.obterArquivoEntidade(request.getIdArquivoImagemCapa());
            entity.setArquivoImagemCapa(arquivoRespDto);
            arquivoService.excluirArquivo(idArquivoOriginal);
        }

        mapper.updateEntityFromDto(entity, request);
        entity.getTipologias().clear();
        entity.getMantenedores().clear();
        cursoRepository.flush();

        for (Long idTipologia : request.getTipologias()) {
            TipologiaTrilhaEntity tipologia = tipologiaTrilhaRepository
                    .findById(idTipologia)
                    .orElseThrow(RecursoNaoEncontradoException::new);

            CursoTipologiaEntity cursoTipologia = new CursoTipologiaEntity();
            cursoTipologia.setCurso(entity);
            cursoTipologia.setTipologia(tipologia);
            entity.getTipologias().add(cursoTipologia);
        }

        vinculaMantenedoresCurso(request, entity);
        entity.setNumDiasBloqueioInscricao(request.getNumDiasBloqueioInscricao());

        return mapper.toDto(cursoRepository.save(entity));
    }

    @Cacheable(cacheNames = "cursos", key = "#filtro")
    public PageableRespDto<CursoRespDto> pesquisar(CursoFiltroDto filtro) {

        DynamicParameters parameters = DynamicParameters.get();
        parameters.appendLike("titulo", filtro.getTitulo() == null ? null : filtro.getTitulo().toUpperCase());
        parameters.append("modalidade", filtro.getModalidade());
        parameters.append("status", filtro.getStatus());

        if (filtro.getPublicado() != null) {
            parameters.appendSimNao("publicado", filtro.getPublicado());
        }

        Integer count = mapper.toInteger(cursoRepository.findOneNative("cursos-paginado-count", parameters));

        PageableRespDto<CursoRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<CursoRespDto> itens = mapper.toMapNativeCursos(cursoRepository.findNative("cursos-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }

    @Cacheable(cacheNames = "cursos", key = "#id")
    public CursoRespDto obter(Long id) throws RecursoNaoEncontradoException {
        CursoEntity entity = cursoRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        return mapper.toDto(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(cacheNames = "cursos", allEntries = true)
    public void deletar(Long id) throws RecursoNaoEncontradoException, NegocioException {
        CursoEntity entity = cursoRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);

        //verifica se o curso possui inscricoes, caso tenha, não permite a exclusao
        validaCursoContemAlunosInscritos(entity.getId(), MessageKeyEnum.MSG211);

        aulaRepository.deleteAllByModuloIn(moduloRepository.findAllByCursoIdOrderByOrdenacaoAsc(entity.getId()));
        avaliacaoRepository.deleteAllByModuloIn(moduloRepository.findAllByCursoIdOrderByOrdenacaoAsc(entity.getId()));
        moduloRepository.deleteAllByCursoId(entity.getId());
        turmaRepository.deleteAllByCursoId(entity.getId());

        cursoRepository.delete(entity);
    }

    public List<CursoItemRespDto> listar() {
        return mapper.toMapCursoItemList(cursoRepository.findNative("cursos-lista", DynamicParameters.get()));
    }

    public void validaCursoContemAlunosInscritos(Long cursoId, MessageKeyEnum errorMessage) throws NegocioException {
        List<TurmaEntity> turmasAbertas = turmaRepository.findAllByCursoIdAndStatusTurma(cursoId, StatusTurmaEnum.ABERTO);
        long quantidadeInscricoesCurso = inscricaoCursoRepository.obterQuantidadeInscricoesCurso(turmasAbertas.stream().map(TurmaEntity::getIdTurma).collect(Collectors.toList()));
        if (quantidadeInscricoesCurso > 0) {
            throw new NegocioException(errorMessage);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public void gravarAvaliacao(ComentarioReqDto dto) throws RecursoNaoEncontradoException {
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(dto.getId()).orElseThrow(RecursoNaoEncontradoException::new);
        inscricao.setDataConclusao(LocalDateTime.now());
        inscricao.setStatusAndamento(StatusAndamentoCursoEnum.CONCLUIDO);

        inscricaoCursoRepository.save(inscricao);

        FeedbackCursoEntity feedbackCurso = feedbackCursoRepository.findById(inscricao.getId()).orElse(null);

        if (feedbackCurso == null) {
            feedbackCurso = new FeedbackCursoEntity();
        } else {
            feedbackNotaRepository.removerNotasByIdNota(feedbackCurso.getId());
        }

        feedbackCurso.setInscricaoCurso(inscricao);
        feedbackCurso.setDataAvaliacao(LocalDateTime.now());
        feedbackCurso.setDescricao(dto.getDescricao());
        feedbackCurso.setNotas(new ArrayList<>());

        FeedbackNotaEntity feedbackNota;
        Integer soma = 0;

        for (ComentarioNotaReqDto item : dto.getNotas()) {
            soma += item.getValorNota();
            feedbackNota = new FeedbackNotaEntity();
            feedbackNota.setTipo(TipoNotaAvaliacaoEnum.forValue(item.getCodigo()));
            feedbackNota.setValorNota(item.getValorNota());
            feedbackNota.setFeedbackCurso(feedbackCurso);
            feedbackCurso.getNotas().add(feedbackNota);
        }

        BigDecimal notaFinal = new BigDecimal(soma / dto.getNotas().size());
        feedbackCurso.setValorNota(notaFinal.setScale(2, RoundingMode.HALF_UP));

        feedbackCursoRepository.save(feedbackCurso);
    }

    public List<CursoItemRespDto> obterMeusCursosCertificado(Long id) throws ApplicationException {
        return mapper.toMapCursoItemList(cursoRepository.obterMeusCursos(id, 3));
    }

    public Boolean isInstrutorVinculado(Long id) throws RecursoNaoEncontradoException {
        if (!contaRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException();
        }
        Long cursos = cursoRepository.obterNumeroCursosInstrutor(id);
        return cursos != null && cursos > 0;

    }
}
