package br.gov.rj.pcapacitacao.service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.inscricao.*;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.*;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.model.entity.*;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoAulaEnum;
import br.gov.rj.pcapacitacao.model.mapper.AvaliacaoCursoMapper;
import br.gov.rj.pcapacitacao.model.mapper.InscricaoCursoMapper;
import br.gov.rj.pcapacitacao.repository.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static org.apache.commons.lang3.math.NumberUtils.INTEGER_ONE;

@Service
@AllArgsConstructor
@Data
public class ProgressoService {
    public static final double PROGRESSO_CEM_POR_CENTO = 100.0;
    public static final double PROGRESSO_SETENTA_POR_CENTO = 70.0;

    private final InscricaoCursoRepository inscricaoCursoRepository;
    private final FeedbackCursoRepository feedbackCursoRepository;
    private final InscricaoCursoMapper mapper;
    private final ModuloRepository moduloRepository;
    private final AvaliacaoRepository avaliacaoRepository;
    private final AvaliacaoCursoRepository avaliacaoCursoRepository;
    private final AulaRepository aulaRepository;
    private final AulaConteudoRepository aulaConteudoRepository;
    private final PaginaAulaRepository paginaAulaRepository;
    private final AndamentoCursoRepository andamentoCursoRepository;
    private final AvaliacaoCursoMapper avaliacaoCursoMapper;
    private final UsuarioSessaoService usuarioSessaoService;
    private final AvaliacaoQuestaoRepository avaliacaoQuestaoRepository;
    private final AulaRepository aulaEntityRepository;

    public ProgressoCursoRespDto obterProgressoCurso(Long idInscricao) throws RecursoNaoEncontradoException {
        InscricaoCursoEntity entity = inscricaoCursoRepository.findById(idInscricao).orElseThrow(RecursoNaoEncontradoException::new);

        ProgressoCursoRespDto dto = new ProgressoCursoRespDto();

        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("curso", entity.getTurma().getCurso().getId());
        parameters.append("inscricao", idInscricao);

        List<ItemProgressoDto> itens = mapper.toMapProgressoItemList(inscricaoCursoRepository.findNative("progresso-curso", parameters));
        ItemProgressoDto prgs = itens.get(0);
        int realizado = prgs.getQtAulaRealizada() + prgs.getQtAvaliacaoRealizada();
        int previsto = prgs.getQtAulaPrevista() + prgs.getQtAvaliacaoPrevista();
        double result;

        if (previsto == 0) {
            result = 0;
        } else {
            BigDecimal value = new BigDecimal(realizado * 100 / previsto);
            result = value.doubleValue();
        }

        Optional<FeedbackCursoEntity> op = feedbackCursoRepository.findByInscricaoCursoId(idInscricao);
        dto.setRespondeuAvaliacao(op.isPresent());

        BigDecimal notaFinal = obterNotaFinal(idInscricao);
        dto.setNotaFinal(notaFinal);

        dto.setId(idInscricao);
        dto.setPercentProgresso(result);
        dto.setQtAvaliacaoRealizada(prgs.getQtAvaliacaoRealizada());
        dto.setStatusCurso(entity.getStatusAndamento());
        dto.setDataInscricao(entity.getDataInscricao().toLocalDate());
        dto.setDataTerminoCurso(entity.getTurma().getDataFimTurma());
        dto.setQtAvaliacaoPrevista(prgs.getQtAvaliacaoPrevista());

        return dto;
    }

    private BigDecimal obterNotaFinal(Long idInscricao) {
        Optional<InscricaoCursoEntity> inscricaoOptional = inscricaoCursoRepository.findById(idInscricao);
        if (inscricaoOptional.isEmpty()) {
            return new BigDecimal(BigInteger.ZERO);
        }

        CursoEntity curso = inscricaoOptional.get().getTurma().getCurso();

        List<ModuloEntity> modulos = moduloRepository.buscarModulosPublicados(curso.getId());
        List<Long> idsModulos = modulos.stream()
                .map(ModuloEntity::getId)
                .toList();

        //Avaliações dos módulos
        List<AvaliacaoEntity> avaliacoes =
                avaliacaoRepository.buscarAvaliacoesPublicadasPorModulos(idsModulos);
        if (avaliacoes.isEmpty()) {
            return new BigDecimal(BigInteger.ZERO);
        }

        List<AvaliacaoCursoEntity> avaliacoesRespondidas = avaliacaoCursoRepository.findByInscricaoCursoId(idInscricao);
        BigDecimal total = avaliacoesRespondidas.stream().map(AvaliacaoCursoEntity::getValorNota).reduce(BigDecimal.ZERO, BigDecimal::add);

        return total.divide(BigDecimal.valueOf(avaliacoes.size()), 2, RoundingMode.HALF_UP);
    }

    public AndamentoItemRespDto obterAndamentoCorrente(Long id) {
        AndamentoCursoEntity entity = andamentoCursoRepository.findAndamentoCorrente(id);

        if (entity == null) {
            return null;
        }

        AndamentoItemRespDto dto = new AndamentoItemRespDto();
        dto.setIdAndamento(entity.getId());
        dto.setIdAula(entity.getAula().getId());
        dto.setIdModulo(entity.getAula().getModulo().getId());
        dto.setIdInscricao(entity.getInscricaoCurso().getId());

        return dto;
    }

    public ProgressoCurso progressoCurso(Long idInscricao)
            throws RecursoNaoEncontradoException {

        //Inscrição / Curso
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(idInscricao).orElseThrow(RecursoNaoEncontradoException::new);
        CursoEntity curso = inscricao.getTurma().getCurso();

        //Módulos do curso
        List<ModuloEntity> modulos = moduloRepository.buscarModulosPublicados(curso.getId());
        if (modulos.isEmpty()) {
            return criarResponseCurso(curso);
        }

        List<Long> idsModulos = modulos.stream()
                .map(ModuloEntity::getId)
                .toList();

        //Aulas dos módulos
        List<AulaEntity> aulas = aulaRepository.buscarAulasPublicadasPorModulos(idsModulos);

        List<Long> idsAulas = aulas.stream()
                .map(AulaEntity::getId)
                .toList();

        //Conteúdos das aulas
        List<AulaConteudoEntity> conteudos = idsAulas.isEmpty()
                ? List.of()
                : aulaConteudoRepository.buscarConteudosPorAulasEtipoMaterialApoio(idsAulas, TipoConteudoAulaEnum.MATERIAL_APOIO);

        //Avaliações dos módulos
        List<AvaliacaoEntity> avaliacoes =
                avaliacaoRepository.buscarAvaliacoesPublicadasPorModulos(idsModulos);

        //Aulas concluídas
        Set<Long> aulasConcluidas = buscarAulasConcluidas(idInscricao);

        //cria um mapa com avaliacões concluidas
        Map<Long, AvaliacaoCursoEntity> avaliacoesConcluidas = buscarAvaliacoesConcluidas(idInscricao);

        //Agrupamentos
        Map<Long, List<AulaEntity>> aulasPorModulo =
                aulas.stream().collect(Collectors.groupingBy(
                        a -> a.getModulo().getId()
                ));

        Map<Long, List<AulaConteudoEntity>> conteudosPorAula =
                conteudos.stream().collect(Collectors.groupingBy(
                        c -> c.getAula().getId()
                ));

        Map<Long, List<AvaliacaoEntity>> avaliacoesPorModulo =
                avaliacoes.stream().collect(Collectors.groupingBy(
                        a -> a.getModulo().getId()
                ));

        ProgressoCurso response = criarResponseCurso(curso);

        modulos.forEach(modulo ->
                response.getModulos().add(
                        mapModulo(
                                modulo,
                                aulasConcluidas,
                                aulasPorModulo,
                                conteudosPorAula,
                                avaliacoesPorModulo,
                                avaliacoesConcluidas
                        )
                )
        );

        return response;
    }

    private ProgressoCurso criarResponseCurso(CursoEntity curso) {
        ProgressoCurso dto = new ProgressoCurso();
        dto.setIdCurso(curso.getId());
        dto.setTituloCurso(curso.getTituloCurso());
        return dto;
    }

    private ProgessoModulo mapModulo(
            ModuloEntity modulo,
            Set<Long> aulasConcluidas,
            Map<Long, List<AulaEntity>> aulasPorModulo,
            Map<Long, List<AulaConteudoEntity>> conteudosPorAula,
            Map<Long, List<AvaliacaoEntity>> avaliacoesPorModulo,
            Map<Long, AvaliacaoCursoEntity> avaliacoesConcluidas) {

        ProgessoModulo mp = new ProgessoModulo();
        mp.setIdModulo(modulo.getId());
        mp.setTituloModulo(modulo.getTitulo());
        mp.setLinksVideosExterno(
                modulo.getLinksVideosExterno().stream()
                        .map(this::mapLinkVideoExternoModulo)
                        .toList()
        );

        List<AulaEntity> aulas =
                aulasPorModulo.getOrDefault(modulo.getId(), List.of());

        mp.setAulas(
                aulas.stream()
                        .map(aula -> mapAula(
                                aula,
                                aulasConcluidas,
                                conteudosPorAula
                        ))
                        .toList()
        );

        mp.setAvaliacoes(
                avaliacoesPorModulo
                        .getOrDefault(modulo.getId(), List.of())
                        .stream()
                        .map(r -> mapAvaliacao(r, avaliacoesConcluidas))
                        .toList()
        );

        return mp;
    }

    private ProgressoAula mapAula(
            AulaEntity aula,
            Set<Long> aulasConcluidas,
            Map<Long, List<AulaConteudoEntity>> conteudosPorAula
    ) {

        ProgressoAula ap = new ProgressoAula();
        ap.setIdAula(aula.getId());
        ap.setTituloAula(aula.getTitulo());
        ap.setConcluido(aulasConcluidas.contains(aula.getId()));
        ap.setTemPaginas(paginaAulaRepository.existsPublicadaByAulaId(aula.getId()));
        ap.setLinksVideosExterno(
                aula.getLinksVideosExterno().stream()
                        .map(this::mapLinkVideoExternoAula)
                        .toList()
        );

        ap.setMateriaisApoio(
                conteudosPorAula
                        .getOrDefault(aula.getId(), List.of())
                        .stream()
                        .map(this::mapMaterialApoioAula)
                        .toList()
        );

        return ap;
    }

    private ProgressoAvaliacao mapAvaliacao(AvaliacaoEntity avaliacao, Map<Long,
            AvaliacaoCursoEntity> avaliacoesConcluidas) {
        ProgressoAvaliacao ap = new ProgressoAvaliacao();
        ap.setIdAvaliacao(avaliacao.getId());
        ap.setTituloAvaliacao(avaliacao.getNome());
        ap.setTempo(avaliacao.getQuantidadeTempoFinalizarAvaliacao());
        ap.setNumeroTentativas(avaliacao.getNumeroTentativas());

        AvaliacaoCursoEntity avaliacaoCursoEntity = avaliacoesConcluidas.get(avaliacao.getId());
        if (avaliacaoCursoEntity != null) {
            ap.setNotaCalculada(avaliacaoCursoEntity.getValorNota());
        }

        return ap;
    }

    private ProgressoAulaMaterialApoio mapMaterialApoioAula(
            AulaConteudoEntity aulaConteudo) {

        ProgressoAulaMaterialApoio ma = new ProgressoAulaMaterialApoio();
        ma.setIdArquivo(aulaConteudo.getArquivo().getId());
        ma.setNmArquivo(aulaConteudo.getArquivo().getNome());
        ma.setTipoConteudoAula(aulaConteudo.getTipoConteudoAula());
        return ma;
    }

    private ProgressoModuloLinks mapLinkVideoExternoModulo(
            ModuloLinksVideosExternosEntity link) {
        ProgressoModuloLinks dto = new ProgressoModuloLinks();
        dto.setNomeLink(link.getNomeLink());
        dto.setUrlLink(link.getUrlLink());
        return dto;
    }

    private ProgressoAulaLinks mapLinkVideoExternoAula(
            AulaLinksVideosExternosEntity link) {
        ProgressoAulaLinks dto = new ProgressoAulaLinks();
        dto.setNomeLink(link.getNomeLink());
        dto.setUrlLink(link.getUrlLink());
        return dto;
    }

    private Set<Long> buscarAulasConcluidas(Long idInscricao) {
        return andamentoCursoRepository.findAllByInscricao(idInscricao).stream()
                .map(a -> a.getAula().getId())
                .collect(Collectors.toSet());
    }


    private Map<Long, AvaliacaoCursoEntity> buscarAvaliacoesConcluidas(Long idInscricao) {
        List<AvaliacaoCursoEntity> list = avaliacaoCursoRepository.findByInscricaoCursoId(idInscricao);

        return list.stream().collect(Collectors.toMap(
                item -> item.getAvaliacao().getId(),
                item -> item
        ));
    }

    public ResultadoAvaliacaoRespDto quantidadeTentativasAvaliacao(Long inscricaoId, Long avaliacaoId) throws RecursoNaoEncontradoException {
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(inscricaoId).orElseThrow(RecursoNaoEncontradoException::new);
        AvaliacaoEntity avaliacao = avaliacaoRepository.findById(avaliacaoId).orElseThrow(RecursoNaoEncontradoException::new);

        Optional<AvaliacaoCursoEntity> avaliacaoCursoEntityOptional =
                avaliacaoCursoRepository.findByInscricaoCursoIdAndAvaliacaoId(inscricao.getId(), avaliacao.getId());

        if (avaliacaoCursoEntityOptional.isEmpty()) {
            ResultadoAvaliacaoRespDto response = avaliacaoCursoMapper.toDto(new AvaliacaoCursoEntity());
            response.setIdInscricao(inscricao.getId());
            response.setIdAvaliacao(avaliacao.getId());
            response.setTentativasRealizadas(0);

            return response;
        }

        return avaliacaoCursoMapper.toDto(avaliacaoCursoEntityOptional.get());
    }

    public AvaliacaoCursoEntity registrarTentativaAvaliacao(Long inscricaoId, Long idAvaliacao) throws NegocioException, RecursoNaoEncontradoException {
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(inscricaoId).orElseThrow(RecursoNaoEncontradoException::new);
        AvaliacaoEntity avaliacao = avaliacaoRepository.findById(idAvaliacao).orElseThrow(RecursoNaoEncontradoException::new);

        Optional<AvaliacaoCursoEntity> avaliacaoCursoEntityOptional =
                avaliacaoCursoRepository.findByInscricaoCursoIdAndAvaliacaoId(inscricao.getId(), avaliacao.getId());

        //primeira tentativa
        if (avaliacaoCursoEntityOptional.isEmpty()) {
            AvaliacaoCursoEntity avaliacaoCursoEntity = buildPrimeiraAvalicaoCursoEntity(avaliacao, inscricao);
            avaliacaoCursoRepository.save(avaliacaoCursoEntity);
            return avaliacaoCursoEntity;
        } else { //nova tentativa

            AvaliacaoCursoEntity avaliacaoCursoEntity = avaliacaoCursoEntityOptional.get();

            //Se atingir numero máximo de tentativas não permite registrar uma nova tentativa
            if (avaliacaoCursoEntity.getNumeroTentativas() >= avaliacao.getNumeroTentativas()) {
                throw new NegocioException(MessageKeyEnum.MSG062);
            }

            avaliacaoCursoEntity.setDataAvaliacao(LocalDateTime.now());
            avaliacaoCursoEntity.setNumeroTentativas(avaliacaoCursoEntity.getNumeroTentativas() != null ?
                    avaliacaoCursoEntity.getNumeroTentativas() + 1 : INTEGER_ONE);
            avaliacaoCursoRepository.save(avaliacaoCursoEntity);

            return avaliacaoCursoEntity;
        }
    }

    private AvaliacaoCursoEntity buildPrimeiraAvalicaoCursoEntity(AvaliacaoEntity avaliacao, InscricaoCursoEntity inscricao) {
        AvaliacaoCursoEntity avaliacaoCursoEntity = new AvaliacaoCursoEntity();
        avaliacaoCursoEntity.setAvaliacao(avaliacao);
        avaliacaoCursoEntity.setInscricaoCurso(inscricao);
        avaliacaoCursoEntity.setDataAvaliacao(LocalDateTime.now());
        avaliacaoCursoEntity.setNumeroTentativas(INTEGER_ONE);
        avaliacaoCursoEntity.setValorNota(BigDecimal.ZERO);
        return avaliacaoCursoEntity;
    }

    public RegistrarAvaliacaoRespDto registrarAvaliacao(Long inscricaoId, @Valid RegistrarAvaliacaoReqDto request) throws RecursoNaoEncontradoException, NegocioException {
        if (!inscricaoId.equals(request.getIdInscricao())) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        validacaoSegurancaUsuarioLogadoUsuarioRequisicao(request);

        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(inscricaoId).orElseThrow(RecursoNaoEncontradoException::new);
        AvaliacaoEntity avaliacao = avaliacaoRepository.findById(request.getIdAvaliacao()).orElseThrow(RecursoNaoEncontradoException::new);
        RegistrarAvaliacaoRespDto response = new RegistrarAvaliacaoRespDto(avaliacao.getId(), inscricao.getId());

        AvaliacaoCursoEntity avaliacaoCursoEntity = registrarTentativaAvaliacao(request.getIdInscricao(), request.getIdAvaliacao());

        //cria um mapa com as respostas do aluno
        Map<Long, RegistrarAvaliacaoQuestaoReqDto> respostasDoAluno =
                request.getRespostas()
                        .stream()
                        .collect(Collectors.toMap(
                                RegistrarAvaliacaoQuestaoReqDto::getIdQuestao,
                                r -> r
                        ));

        List<AvaliacaoQuestaoEntity> questoesRespondidas = avaliacaoQuestaoRepository.findAllByAvaliacaoCursoId(avaliacaoCursoEntity.getId());

        //verifica se já tem questões respondidas
        if (questoesRespondidas.isEmpty()) {//nenhuma questão respondida
            List<QuestaoEntity> questoes = avaliacao.getQuestoes();
            for (QuestaoEntity questao : questoes) {

                RegistrarAvaliacaoQuestaoReqDto respostaAluno = respostasDoAluno.get(questao.getId());
                AvaliacaoQuestaoEntity avaliacaoQuestaoEntity =
                        buildAvaliacaoQuestao(questao, avaliacaoCursoEntity, respostaAluno);
                buildRespostaRegistrarAvaliacao(avaliacaoQuestaoEntity, response);
                avaliacaoQuestaoRepository.save(avaliacaoQuestaoEntity);
            }
        } else {//atualiza as questoes respondidas
            for (AvaliacaoQuestaoEntity questaoRespondida : questoesRespondidas) {
                QuestaoEntity questao = questaoRespondida.getQuestao();
                RegistrarAvaliacaoQuestaoReqDto respostaAluno = respostasDoAluno.get(questao.getId());

                //verifica se acertou a resposta
                if (respostaAluno.getResposta().equals(questao.getResposta())) {
                    questaoRespondida.setValorNota(questao.getValorNota());
                } else {
                    questaoRespondida.setValorNota(BigDecimal.ZERO);
                }
                buildRespostaRegistrarAvaliacao(questaoRespondida, response);
                avaliacaoQuestaoRepository.save(questaoRespondida);
            }
        }

        registraNotaAvaliacao(inscricao, avaliacao);
        verificaSeConcluiuTodasAsAvaliacoes(inscricao);
        return response;
    }

    private void validacaoSegurancaUsuarioLogadoUsuarioRequisicao(@Valid RegistrarAvaliacaoReqDto request)
            throws RecursoNaoEncontradoException, NegocioException {
        UsuarioSessaoDto usuario;
        try {
            usuario = usuarioSessaoService.obterUsuario();
        } catch (ApplicationException e) {
            throw new NegocioException(MessageKeyEnum.MSG214);
        }

        if (usuario == null || usuario.getIdConta() == null) {
            throw new NegocioException(MessageKeyEnum.MSG061);
        }

        if (!Boolean.TRUE.equals(usuario.isAluno())) {
            throw new NegocioException(MessageKeyEnum.MSG214);
        }

        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(request.getIdInscricao())
                .orElseThrow(RecursoNaoEncontradoException::new);

        if (inscricao.getConta() == null || !usuario.getIdConta().equals(inscricao.getConta().getId())) {
            throw new NegocioException(MessageKeyEnum.MSG214);
        }
    }

    public BigDecimal somaNotaMaximaDeUmCurso(Long cursoId) {
        //Módulos do curso
        List<ModuloEntity> modulos = moduloRepository.buscarModulosPublicados(cursoId);
        List<Long> idsModulos = modulos.stream()
                .map(ModuloEntity::getId)
                .toList();

        //Avaliações dos módulos
        List<AvaliacaoEntity> todasAsAvaliacoesDoCurso =
                avaliacaoRepository.buscarAvaliacoesPublicadasPorModulos(idsModulos);
        List<QuestaoEntity> questoes = new ArrayList<>();
        for (AvaliacaoEntity ava : todasAsAvaliacoesDoCurso) {
            questoes.addAll(ava.getQuestoes());
        }

        return questoes.stream()
                .map(QuestaoEntity::getValorNota)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private void verificaSeConcluiuTodasAsAvaliacoes(InscricaoCursoEntity inscricao) {
        CursoEntity curso = inscricao.getTurma().getCurso();

        //Módulos do curso
        List<ModuloEntity> modulos = moduloRepository.buscarModulosPublicados(curso.getId());
        List<Long> idsModulos = modulos.stream()
                .map(ModuloEntity::getId)
                .toList();

        //Avaliações dos módulos
        List<AvaliacaoEntity> todasAsAvaliacoesDoCurso =
                avaliacaoRepository.buscarAvaliacoesPublicadasPorModulos(idsModulos);

        BigDecimal notaMaximaCurso = somaNotaMaximaDeUmCurso(curso.getId());

        List<AvaliacaoCursoEntity> avaliacoesRealizadas = avaliacaoCursoRepository.findByInscricaoCursoId(inscricao.getId());

        //se ele fez todas as avaliações do curso, então atualiza a nota em inscricao_curso
        if (todasAsAvaliacoesDoCurso.size() == avaliacoesRealizadas.size()) {

            BigDecimal somaDeTodasAsNotasQueOAlunoRealizou = avaliacoesRealizadas.stream()
                    .map(AvaliacaoCursoEntity::getValorNota)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal result = somaDeTodasAsNotasQueOAlunoRealizou.divide(notaMaximaCurso, 2, RoundingMode.HALF_UP);
            BigDecimal mediaFinal = result.multiply(new BigDecimal(100));

            inscricao.setValorNotaFinal(mediaFinal);
            inscricaoCursoRepository.save(inscricao);
        }

    }

    private void buildRespostaRegistrarAvaliacao(AvaliacaoQuestaoEntity avaliacaoQuestaoEntity,
                                                 RegistrarAvaliacaoRespDto response) {
        Long idQuestao = avaliacaoQuestaoEntity.getQuestao().getId();
        Boolean acertou = !avaliacaoQuestaoEntity.getValorNota().equals(BigDecimal.ZERO);

        response.getRespostas().add(new RegistrarAvaliacaoQuestaoRespDto(idQuestao, acertou));
    }

    private void registraNotaAvaliacao(InscricaoCursoEntity inscricao, AvaliacaoEntity avaliacao) {
        BigDecimal notaFinal = BigDecimal.ZERO;

        Optional<AvaliacaoCursoEntity> avaliacaoCursoEntityOptional =
                avaliacaoCursoRepository.findByInscricaoCursoIdAndAvaliacaoId(inscricao.getId(), avaliacao.getId());

        if (avaliacaoCursoEntityOptional.isPresent()) {
            AvaliacaoCursoEntity avaliacaoCursoEntity = avaliacaoCursoEntityOptional.get();
            List<AvaliacaoQuestaoEntity> questoesRespondidas = avaliacaoQuestaoRepository.findAllByAvaliacaoCursoId(avaliacaoCursoEntity.getId());

            notaFinal = questoesRespondidas.stream().map(AvaliacaoQuestaoEntity::getValorNota).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal notaAnterior = avaliacaoCursoEntity.getValorNota() != null ? avaliacaoCursoEntity.getValorNota() : BigDecimal.ZERO;
            avaliacaoCursoEntity.setValorNota(notaFinal.max(notaAnterior));

            avaliacaoCursoRepository.save(avaliacaoCursoEntity);
        }
    }


    private static AvaliacaoQuestaoEntity buildAvaliacaoQuestao(QuestaoEntity questao, AvaliacaoCursoEntity avaliacaoCursoEntity, RegistrarAvaliacaoQuestaoReqDto respostaAluno) {
        AvaliacaoQuestaoEntity avaliacaoQuestaoEntity = new AvaliacaoQuestaoEntity();
        avaliacaoQuestaoEntity.setAvaliacaoCurso(avaliacaoCursoEntity);
        avaliacaoQuestaoEntity.setQuestao(questao);

        //verifica se acertou a resposta
        if (respostaAluno.getResposta().equals(questao.getResposta())) {
            avaliacaoQuestaoEntity.setValorNota(questao.getValorNota());
        } else {
            avaliacaoQuestaoEntity.setValorNota(BigDecimal.ZERO);
        }
        return avaliacaoQuestaoEntity;
    }


    @Transactional
    public void registrarAula(Long id, RegistrarAulaReqDto dto) throws RecursoNaoEncontradoException, NegocioException {
        if (id.compareTo(dto.getIdInscricao()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(dto.getIdInscricao()).orElseThrow(RecursoNaoEncontradoException::new);
        AulaEntity aula = aulaEntityRepository.findById(dto.getIdAula()).orElseThrow(RecursoNaoEncontradoException::new);
        AndamentoCursoEntity andamento = andamentoCursoRepository.findByInscricaoAndAula(dto.getIdInscricao(), dto.getIdAula());

        if (andamento != null) {
            inscricao.setIdUltimoAndamento(null);
            inscricao.setStatusAndamento(StatusAndamentoCursoEnum.NAOINICIADO);
            inscricaoCursoRepository.save(inscricao);
            andamentoCursoRepository.delete(andamento);
            return;
        }

        andamento = new AndamentoCursoEntity();
        andamento.setDataAndamento(LocalDate.now());
        andamento.setInscricaoCurso(inscricao);
        andamento.setAula(aula);

        andamento = andamentoCursoRepository.save(andamento);
        inscricao.setIdUltimoAndamento(andamento.getId());
        inscricao.setStatusAndamento(StatusAndamentoCursoEnum.EMANDAMENTO);
        inscricaoCursoRepository.save(inscricao);
    }

    public List<AulaCursoRespDto> obterAulas(Long id, Long idModulo) {
        return aulaEntityRepository.findByInscricaoModulo(id, idModulo);
    }

    public List<AvaliacaoCursoRespDto> obterAvaliacoes(Long id, Long idModulo) {
        return avaliacaoCursoRepository.findByInscricaoModulo(id, idModulo);
    }

    @Transactional
    public void iniciarCurso(Long idInscricao) throws RecursoNaoEncontradoException {
        InscricaoCursoEntity entity = inscricaoCursoRepository.findById(idInscricao).orElseThrow(RecursoNaoEncontradoException::new);

        entity.setStatusAndamento(StatusAndamentoCursoEnum.INICIADO);
        entity.setDataInicio(LocalDateTime.now());

        inscricaoCursoRepository.save(entity);
    }

    public Boolean obterCertificadoHabilitado(Long idInscricao) throws RecursoNaoEncontradoException {
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(idInscricao).orElseThrow(RecursoNaoEncontradoException::new);
        if (inscricao.getStatusAndamento().equals(StatusAndamentoCursoEnum.CANCELADO)
                || inscricao.getStatusAndamento().equals(StatusAndamentoCursoEnum.ABANDONO)) {
            return Boolean.FALSE;
        }

        ProgressoCursoRespDto dto = obterProgressoCurso(idInscricao);
        boolean progressoOk = dto.getPercentProgresso() >= PROGRESSO_CEM_POR_CENTO;
        boolean notaOk = inscricao.getValorNotaFinal() != null && inscricao.getValorNotaFinal().compareTo(new BigDecimal(PROGRESSO_SETENTA_POR_CENTO)) >= 0;
        FeedbackCursoEntity feedback = feedbackCursoRepository.findByInscricaoCursoId(idInscricao).orElse(null);
        boolean feedbackOk = feedback != null;

        return progressoOk && notaOk && feedbackOk;
    }

    public Boolean obterAvaliacaoHabilitado(Long idInscricao) throws RecursoNaoEncontradoException {
        ProgressoCursoRespDto dto = obterProgressoCurso(idInscricao);
        return dto.getPercentProgresso() >= PROGRESSO_CEM_POR_CENTO &&
                dto.getQtAvaliacaoPrevista() >= dto.getQtAvaliacaoRealizada() && !dto.getRespondeuAvaliacao();
    }

    public Boolean obterCursoAbandonado(Long id) throws RecursoNaoEncontradoException {
        ProgressoCursoRespDto dto = obterProgressoCurso(id);
        if (dto.getStatusCurso().equals(StatusAndamentoCursoEnum.ABANDONO)) {
            return Boolean.TRUE;
        }
        StatusAndamentoCursoEnum[] status = {StatusAndamentoCursoEnum.EMANDAMENTO, StatusAndamentoCursoEnum.INICIADO, StatusAndamentoCursoEnum.NAOINICIADO};

        boolean statusAndamento = Arrays.asList(status).contains(dto.getStatusCurso());
        boolean turmaFinalizada = dto.getDataTerminoCurso().isBefore(LocalDate.now());
        return turmaFinalizada && statusAndamento;
    }

    public Long quantidadeTentativasRestantes(Long id) throws RecursoNaoEncontradoException {
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        Integer result = null;
        if (inscricao.getStatusAndamento().compareTo(StatusAndamentoCursoEnum.EMANDAMENTO) != 0) {
            return 0L;
        }

        Object[][] values = inscricaoCursoRepository.getQuantidadeTentativasRestantes(id);

        if (values == null) {
            return 0L;
        }

        BigDecimal qtTentativas = (BigDecimal) values[0][1];
        return qtTentativas.longValue();
    }
}
