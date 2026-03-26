package br.gov.rj.pcapacitacao.service;

import static org.apache.commons.lang3.math.NumberUtils.INTEGER_ONE;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import br.gov.rj.pcapacitacao.service.utils.StringUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AnaliseInscricaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AndamentoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AulaCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AvaliacaoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.CancelamentoInscricaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.CancelamentoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ContaTurmaReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricoesReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ItemAnaliseInscricaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ItemProgressoDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ProgressoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.RegistrarAulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.RegistrarAvaliacaoQuestaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.RegistrarAvaliacaoQuestaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.RegistrarAvaliacaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.RegistrarAvaliacaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ResultadoAvaliacaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.TurmaContasReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.AlunoInscricaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.ProgessoModulo;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.ProgressoAula;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.ProgressoAulaMaterialApoio;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.ProgressoAulaLinks;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.ProgressoAvaliacao;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.ProgressoCurso;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.ProgressoModuloLinks;
import br.gov.rj.pcapacitacao.model.dto.painel.PainelFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.parametros.ParametroRespDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.model.entity.AndamentoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.AulaConteudoEntity;
import br.gov.rj.pcapacitacao.model.entity.AulaEntity;
import br.gov.rj.pcapacitacao.model.entity.AulaLinksVideosExternosEntity;
import br.gov.rj.pcapacitacao.model.entity.AvaliacaoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.AvaliacaoEntity;
import br.gov.rj.pcapacitacao.model.entity.AvaliacaoQuestaoEntity;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.FeedbackCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloLinksVideosExternosEntity;
import br.gov.rj.pcapacitacao.model.entity.NumeroInscricaoEntity;
import br.gov.rj.pcapacitacao.model.entity.QuestaoEntity;
import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import br.gov.rj.pcapacitacao.model.enums.MotivoCancelamentoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusInscricaoCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoAulaEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoInscricaoCursoEnum;
import br.gov.rj.pcapacitacao.model.mapper.AulaMapper;
import br.gov.rj.pcapacitacao.model.mapper.AvaliacaoCursoMapper;
import br.gov.rj.pcapacitacao.model.mapper.InscricaoCursoMapper;
import br.gov.rj.pcapacitacao.model.mapper.ModuloMapper;
import br.gov.rj.pcapacitacao.repository.AndamentoCursoRepository;
import br.gov.rj.pcapacitacao.repository.AulaConteudoRepository;
import br.gov.rj.pcapacitacao.repository.AulaRepository;
import br.gov.rj.pcapacitacao.repository.AvaliacaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.AvaliacaoQuestaoRepository;
import br.gov.rj.pcapacitacao.repository.AvaliacaoRepository;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.FeedbackCursoRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import br.gov.rj.pcapacitacao.repository.NumeroInscricaoRepository;
import br.gov.rj.pcapacitacao.repository.TurmaRepository;
import br.gov.rj.pcapacitacao.service.utils.DateUtils;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class InscricaoService {
    public static final double PROGRESSO_CEM_POR_CENTO = 100.0;
    public static final double PROGRESSO_SETENTA_POR_CENTO = 70.0;

    private final String DIAS_CANCELAMENTO_INSCRICAO = "DIAS_CANCEL_INSCRIC";
    private final String PERCENTUAL_CANCELAMENTO_INSCRICAO = "PERC_CANCEL_INSCRIC";
    private final String DIAS_BLOQUEIO_INSCR = "DIAS_BLOQUEIO_INSCR";
    private final ModuloRepository moduloRepository;
    private final AulaRepository aulaRepository;
    private final AulaConteudoRepository aulaConteudoRepository;
    private final AvaliacaoRepository avaliacaoRepository;
    private MailService mailService;
    private InscricaoCursoRepository inscricaoCursoRepository;
    private ContaRepository contaRepository;
    private TurmaRepository turmaRepository;
    private InscricaoCursoMapper mapper;
    private ModuloMapper moduloMapper;
    private AvaliacaoCursoMapper avaliacaoCursoMapper;
    private NumeroInscricaoRepository numeroInscricaoRepository;
    private CursoRepository cursoRepository;
    private UsuarioSessaoService usuarioSessaoService;
    private AndamentoCursoRepository andamentoCursoRepository;
    private AulaRepository aulaEntityRepository;
    private ModuloRepository moduloEntityRepository;
    private AulaMapper aulaMapper;
    private AvaliacaoCursoRepository avaliacaoCursoRepository;
    private AvaliacaoQuestaoRepository avaliacaoQuestaoRepository;
    private FeedbackCursoRepository feedbackCursoRepository;
    private ParametroService parametroService;

    private final BigDecimal PECENTUAL_MINIMO_DE_APROVACAO_AVALIACAO = BigDecimal.valueOf(0.70);

    @SuppressWarnings("unused")
    private String obterTextoConfirmacaoInscricao(String curso, String link) {
        StringBuilder sb = new StringBuilder();

        sb.append("Prezado(a) aluno(a),\n\n");
        sb.append("Sua inscrição no curso %s da EGesperj foi concluída com sucesso. \n\n");
        sb.append("Acesse o conteúdo através do link %s e fique atento ao prazo para conclusão das atividades.\n\n");
        sb.append("Bons estudos!\n\n");
        sb.append("Atenciosamente,\n\n");
        sb.append("Escola de Gestão de Pessoas do Estado do Rio de Janeiro");
        String result = String.format(sb.toString(), curso, link);

        return result;
    }

    @SuppressWarnings("unused")
    private String obterTextoReprovacao(String curso, String link) {
        StringBuilder sb = new StringBuilder();

        sb.append("Prezado(a) aluno(a),\n\n");
        sb.append("Sua inscrição no curso %s da EGesperj foi rejeitada. \n\n");

        sb.append("Atenciosamente,\n\n");
        sb.append("Escola de Gestão de Pessoas do Estado do Rio de Janeiro");
        String result = String.format(sb.toString(), curso, link);

        return result;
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

    public List<ContaTurmaReqDto> obterInscricoesByContaTurma(Long idConta, Long idTurma) {
        List<InscricaoCursoEntity> itens = inscricaoCursoRepository.obterInscricoesByContaCurso(idConta, idTurma);
        ContaTurmaReqDto dto;
        List<ContaTurmaReqDto> result = new ArrayList<>();

        for (InscricaoCursoEntity item : itens) {
            if (itens != null && !itens.isEmpty()) {
                dto = new ContaTurmaReqDto();
                dto.setIdConta(item.getConta().getId());
                dto.setIdTurma(item.getTurma().getIdTurma());
                result.add(dto);
            }
        }

        return result;
    }

    public List<ContaTurmaReqDto> obterInscricoesExistentes(InscricoesReqDto contas) {
        List<InscricaoCursoEntity> itens;
        List<ContaTurmaReqDto> result = new ArrayList<>();
        ContaTurmaReqDto dto;

        for (ContaTurmaReqDto item : contas.getContaTurmaList()) {
            itens = inscricaoCursoRepository.obterInscricoesByContaCurso(item.getIdConta(), item.getIdTurma());
            if (itens != null && !itens.isEmpty()) {
                dto = new ContaTurmaReqDto();
                dto.setIdConta(item.getIdConta());
                dto.setIdTurma(item.getIdTurma());
                result.add(dto);
            }
        }

        return result;
    }

    @Transactional
    public InscricaoCursoRespDto incluir(Long idConta, Long idTurma, ContaEntity contaadm) throws RecursoNaoEncontradoException, NegocioException {
        TurmaEntity turma = turmaRepository.findById(idTurma).orElseThrow(RecursoNaoEncontradoException::new);
        CursoEntity curso = turma.getCurso();
        ContaEntity conta = contaRepository.findById(idConta).orElseThrow(RecursoNaoEncontradoException::new);

        // não permite inscrição se há suspensão
        InscricaoCursoEntity ultima = obterUltimaInscricaoSuspensa(idConta, curso.getId());
        if (ultima != null) {
            LocalDate novaData = ultima.getDataInscricao().toLocalDate().plusDays(curso.getPrazoConclusao() + curso.getNumDiasBloqueioInscricao() + 1);
            throw new NegocioException(MessageKeyEnum.MSG224, DateUtils.toString(novaData, "dd/MM/yyyy"));
        }

        // não permite inscrição se já está inscrito no curso
        List<InscricaoCursoEntity> lista = inscricaoCursoRepository.obterInscricoesByContaCurso(idConta, turma.getIdTurma());

        if (lista != null && !lista.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG205);
        }

        // Verifica se a turma está aberta
        if (turma.getStatusInscricaoTurma() == StatusTurmaEnum.EM_BREVE) {
            throw new NegocioException(MessageKeyEnum.MSG206);
        }

        // verifica número de vagas
        if (!turma.getIlimitada()) {
            Integer vagas = turma.getQuantidadeVagas();
            Long qtInscritos = inscricaoCursoRepository.getQuantidadeInscritosTurma(turma.getIdTurma());
            if (vagas.equals(qtInscritos.intValue())) {
                throw new NegocioException(MessageKeyEnum.MSG206);
            }
        }

        InscricaoCursoEntity inscricao = new InscricaoCursoEntity();

        inscricao.setConta(conta);
        inscricao.setTurma(turma);
        inscricao.setCancelamentoAdm(Boolean.FALSE);
        inscricao.setNumeroInscricao(obterNumeroInscricao(LocalDateTime.now().getYear()));

        if (contaadm != null) {
            inscricao.setContaAdm(contaadm);
        }

        if (curso.getTipoInscricao().equals(TipoInscricaoCursoEnum.APROVACAO_INDIVIDUAL)) {
            inscricao.setStatusInscricao(StatusInscricaoCursoEnum.PENDENTE);
        } else {
            inscricao.setStatusInscricao(StatusInscricaoCursoEnum.APROVADA);
        }

        inscricao = inscricaoCursoRepository.save(inscricao);

        if (inscricao.getStatusInscricao().equals(StatusInscricaoCursoEnum.APROVADA)) {
//            mailService.enviarEmail("fenix@tarea.local",
//                "jaime.oliveira@tarea.com.br",
//                "Confirmação de Inscrição",
//                obterTextoConfirmacaoInscricao(turma.getCurso().getTituloCurso(), "link de acesso")
//        );
        }

        return mapper.toDto(inscricao);
    }

    @Transactional
    public InscricaoCursoRespDto cancelarPeloAdm(Long id) throws RecursoNaoEncontradoException, NegocioException, ApplicationException {
        if (id == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);

        if (inscricao.getStatusAndamento().getCodigo().equals(StatusAndamentoCursoEnum.CONCLUIDO.getCodigo())) {
            throw new NegocioException(MessageKeyEnum.MSG222);
        }

        ParametroRespDto paramDto = parametroService.obter(DIAS_CANCELAMENTO_INSCRICAO);
        LocalDateTime dtLimiteCancelamento = inscricao.getDataInscricao().plusDays(Integer.decode(paramDto.getValor()));
        LocalDateTime dtAtual = LocalDateTime.now();

        if (dtLimiteCancelamento.isBefore(dtAtual)) {
            throw new NegocioException(MessageKeyEnum.MSG223);
        }

        UsuarioSessaoDto usuario = usuarioSessaoService.obterUsuario();

        inscricao.setDtCancelamento(LocalDateTime.now());
        inscricao.setStatusInscricao(StatusInscricaoCursoEnum.CANCELADA);
        inscricao.setStatusAndamento(StatusAndamentoCursoEnum.CANCELADO);
        inscricao.setMotivoCancelamento(MotivoCancelamentoEnum.OUTRO);
        inscricao.setCancelamentoAdm(Boolean.TRUE);

        ContaEntity conta = contaRepository.findById(usuario.getIdConta()).orElseThrow(RecursoNaoEncontradoException::new);
        inscricao.setContaAdm(conta);

        inscricaoCursoRepository.save(inscricao);

        return mapper.toDto(inscricao);
    }

    @Transactional
    public InscricaoCursoRespDto cancelar(Long id, CancelamentoInscricaoReqDto cancelamento) throws NegocioException, RecursoNaoEncontradoException {
        if (!id.equals(cancelamento.getId())) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        LocalDateTime dtAtual = LocalDateTime.now();

        if (!podeCancelarInscricao(id)) {
            throw new NegocioException(MessageKeyEnum.MSG223);
        }

        if (inscricao.getStatusAndamento().getCodigo().equals(StatusAndamentoCursoEnum.CONCLUIDO.getCodigo())) {
            throw new NegocioException(MessageKeyEnum.MSG222);
        }

        inscricao.setDtCancelamento(dtAtual);
        inscricao.setStatusInscricao(StatusInscricaoCursoEnum.CANCELADA);
        inscricao.setStatusAndamento(StatusAndamentoCursoEnum.CANCELADO);
        inscricao.setMotivoCancelamento(cancelamento.getMotivoCancelamento());
        inscricao.setCancelamentoAdm(Boolean.FALSE);

        inscricaoCursoRepository.save(inscricao);

        return mapper.toDto(inscricao);
    }

    public Boolean podeCancelarInscricao(Long idInscricao) throws RecursoNaoEncontradoException, NegocioException {
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(idInscricao).orElseThrow(RecursoNaoEncontradoException::new);
        ParametroRespDto paramDto = null;
        LocalDateTime dataInicio = inscricao.getDataInicio();
        LocalDateTime dtLimiteCancelamento = null;
        Double diasParaCancelamento = null;
        Double parcentualCorte = null;
        
        if (dataInicio == null) {
        	return true;
        }
        
        Integer prazoConclusao = inscricao.getTurma().getCurso().getPrazoConclusao();
                
        if(prazoConclusao <= 30) {
        	paramDto = parametroService.obter(DIAS_CANCELAMENTO_INSCRICAO);
        	dtLimiteCancelamento = dataInicio.plusDays(Long.valueOf(paramDto.getValor()));
        } else {
        	paramDto = parametroService.obter(PERCENTUAL_CANCELAMENTO_INSCRICAO);
        	parcentualCorte = Double.valueOf(paramDto.getValor());
        	
        	diasParaCancelamento = Double.valueOf(prazoConclusao * (parcentualCorte/100));
        	diasParaCancelamento = Math.floor(diasParaCancelamento);
        	dtLimiteCancelamento = dataInicio.plusDays(diasParaCancelamento.longValue());
        }
        
        LocalDateTime dtAtual = LocalDateTime.now();
       
        return dtAtual.isBefore(dtLimiteCancelamento);
    }
    
    @Transactional
    public String obterNumeroInscricao(Integer nuAno) {
        Optional<NumeroInscricaoEntity> op = numeroInscricaoRepository.findById(nuAno.toString());
        Long numero;

        NumeroInscricaoEntity inscricao;
        if (op.isPresent()) {
            inscricao = (NumeroInscricaoEntity) op.get();
            numero = inscricao.getNuInscricao() + 1;
            inscricao.setNuInscricao(numero);
        } else {
            inscricao = new NumeroInscricaoEntity();
            inscricao.setNuAno(nuAno.toString());
            numero = 1L;
            inscricao.setNuInscricao(numero);
        }

        numeroInscricaoRepository.save(inscricao);

        String formatado = String.format("%08d", numero);
        return nuAno + formatado;
    }

    public PageableRespDto<InscricaoItemListRespDto> pesquisar(@Valid InscricaoFiltroDto filtro) throws ApplicationException {
        UsuarioSessaoDto usuario = usuarioSessaoService.obterUsuario();

        DynamicParameters parameters = DynamicParameters.get();
        String titulo = filtro.getNomeCurso() == null ? null : filtro.getNomeCurso().toUpperCase();
        String nome = filtro.getNomeConta() == null ? null : filtro.getNomeConta().toUpperCase();

        parameters.appendLike("nomeCurso", titulo);
        parameters.appendLike("nomeConta", nome);
        parameters.append("status", filtro.getStatus());
        parameters.append("cpf", filtro.getCpf());
        parameters.append("percentual", filtro.getPercentual());

        if (filtro.getAndamento() != null) {
            if (filtro.getAndamento().equals(StatusAndamentoCursoEnum.CANCELADO.getCodigo())) {
                parameters.append("numandamento", 4);
            } else {
                parameters.append("andamento", filtro.getAndamento());
            }
        }

        if (usuario != null) {
            if (usuario.isAluno() && !usuario.isAdministrador()) {
                parameters.append("conta", usuario.getIdConta());
            }
            if (usuario.isInstrutor() && !usuario.isAdministrador()) {
                parameters.append("idInstrutor", usuario.getIdConta());
            }
        }

        // TODO categorias, progresso, andamentos
        Integer count = mapper.toInteger(inscricaoCursoRepository.findOneNative("inscricao-paginado-count", parameters));

        PageableRespDto<InscricaoItemListRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<InscricaoItemListRespDto> itens = mapper.toMapItemList(inscricaoCursoRepository.findNative("inscricao-paginado", parameters));

        for (InscricaoItemListRespDto item : itens) {
            item.setPodeCancelar(isCancelamentoInscricaoHabilitado(item.getId()));
        }

        pageMap.setContent(itens);

        return pageMap;
    }

    @Transactional
    public void aprovarInscricao(AnaliseInscricaoReqDto dto) throws NegocioException, RecursoNaoEncontradoException {
        for (ItemAnaliseInscricaoReqDto item : dto.getItens()) {
            InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(item.getId()).orElseThrow(RecursoNaoEncontradoException::new);
            if (!inscricao.getStatusInscricao().equals(StatusInscricaoCursoEnum.PENDENTE)) {
                throw new NegocioException(MessageKeyEnum.MSG207);
            }

            inscricao.setStatusInscricao(StatusInscricaoCursoEnum.APROVADA);
            inscricaoCursoRepository.save(inscricao);

            //        mailService.enviarEmail("fenix@tarea.local",
//                "jaime.oliveira@tarea.com.br",
//                "Confirmação de Inscrição",
//                obterTextoConfirmacaoInscricao(turma.getCurso().getTituloCurso(), "link de acesso")
//        );
        }
    }

    @Transactional
    public void reprovarInscricao(AnaliseInscricaoReqDto dto) throws NegocioException, RecursoNaoEncontradoException {
        for (ItemAnaliseInscricaoReqDto id : dto.getItens()) {
            InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(id.getId()).orElseThrow(RecursoNaoEncontradoException::new);
            if (!inscricao.getStatusInscricao().equals(StatusInscricaoCursoEnum.PENDENTE)) {
                throw new NegocioException(MessageKeyEnum.MSG208);
            }
            inscricao.setStatusInscricao(StatusInscricaoCursoEnum.REJEITADA);
            inscricao.setCancelamentoAdm(Boolean.TRUE);
            inscricaoCursoRepository.save(inscricao);

            //        mailService.enviarEmail("fenix@tarea.local",
//                "jaime.oliveira@tarea.com.br",
//                "Confirmação de Inscrição",
//                obterTextoReprovacao(turma.getCurso().getTituloCurso(), "link de acesso")
//        );
        }
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public void incluirLote(TurmaContasReqDto dto) throws RecursoNaoEncontradoException, NegocioException, ApplicationException {
        UsuarioSessaoDto usuario = usuarioSessaoService.obterUsuario();

        ContaEntity conta = contaRepository.findById(usuario.getIdConta()).orElseThrow(RecursoNaoEncontradoException::new);

        for (ContaTurmaReqDto contaTurma : dto.getContas()) {
            incluir(contaTurma.getIdConta(), contaTurma.getIdTurma(), conta);
        }
    }

    public InscricaoCursoRespDto obter(Long id) throws RecursoNaoEncontradoException {
        return inscricaoCursoRepository.findById(id).map(mapper::toDto).orElseThrow(RecursoNaoEncontradoException::new);
    }

    //progresso curso

    @Transactional
    public void iniciarCurso(Long idInscricao) throws RecursoNaoEncontradoException {
        InscricaoCursoEntity entity = inscricaoCursoRepository.findById(idInscricao).orElseThrow(RecursoNaoEncontradoException::new);

        entity.setStatusAndamento(StatusAndamentoCursoEnum.INICIADO);
        entity.setDataInicio(LocalDateTime.now());

        inscricaoCursoRepository.save(entity);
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

    public Boolean isCancelamentoInscricaoHabilitado(Long idInscricao) throws RecursoNaoEncontradoException, NegocioException {
        ProgressoCursoRespDto dto = obterProgressoCurso(idInscricao);
        ParametroRespDto paramDto = parametroService.obter(DIAS_CANCELAMENTO_INSCRICAO);
        LocalDate dtLimiteCancelamento = dto.getDataInscricao().plusDays(Integer.decode(paramDto.getValor()));
        LocalDate dtAtual = LocalDate.now();

        if (dto.getStatusCurso().equals(StatusAndamentoCursoEnum.CONCLUIDO)) {
            return Boolean.FALSE;
        }

        if (dtLimiteCancelamento.isBefore(dtAtual)) {
            return Boolean.FALSE;
        }

        return true;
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

    public List<AulaCursoRespDto> obterAulas(Long id, Long idModulo) {
        return aulaEntityRepository.findByInscricaoModulo(id, idModulo);
    }

    public List<AvaliacaoCursoRespDto> obterAvaliacoes(Long id, Long idModulo) {
        return avaliacaoCursoRepository.findByInscricaoModulo(id, idModulo);
    }

    private Long getDuracao(String horarioInicio, String horarioFim) {
        if (horarioInicio == null || horarioFim == null) {
            return null;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        LocalTime inicio = LocalTime.parse(horarioInicio, formatter);
        LocalTime fim = LocalTime.parse(horarioFim, formatter);

        return Duration.between(inicio, fim).toMinutes();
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
        InscricaoCursoEntity inscricao = buscarInscricao(idInscricao);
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

    private InscricaoCursoEntity buscarInscricao(Long idInscricao) throws RecursoNaoEncontradoException {
        return inscricaoCursoRepository.findById(idInscricao)
                .orElseThrow(RecursoNaoEncontradoException::new);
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

    public PageableRespDto<AlunoInscricaoRespDto> pesquisarAlunosInscritos(PainelFiltroDto filtro) {
        DynamicParameters parameters = getParametros(filtro);
        Integer count = mapper.toInteger(inscricaoCursoRepository.findOneNative("alunos-inscritos-count", parameters));
        PageableRespDto<AlunoInscricaoRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());
        List<AlunoInscricaoRespDto> itens = mapper.toAlunoInscricaoItemList(inscricaoCursoRepository.findNative("alunos-inscritos-paginado", parameters));

        for (AlunoInscricaoRespDto item : itens) {
            item.setCpf(StringUtil.mascararCpf(item.getCpf()));
        }

        pageMap.setContent(itens);

        return pageMap;
    }

    public PageableRespDto<AlunoInscricaoRespDto> pesquisarAlunosCursoConcluido(PainelFiltroDto filtro) {
        filtro.setAndamento(StatusAndamentoCursoEnum.CONCLUIDO.getCodigo());
        DynamicParameters parameters = getParametros(filtro);
        Integer count = mapper.toInteger(inscricaoCursoRepository.findOneNative("alunos-concluidos-count", parameters));
        PageableRespDto<AlunoInscricaoRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());
        List<AlunoInscricaoRespDto> itens = mapper.toAlunoCursoConcluidoItemList(inscricaoCursoRepository.findNative("alunos-concluidos-paginado", parameters));

        for (AlunoInscricaoRespDto item : itens) {
            item.setCpf(StringUtil.mascararCpf(item.getCpf()));
        }

        pageMap.setContent(itens);

        return pageMap;
    }

    public PageableRespDto<AlunoInscricaoRespDto> pesquisarAlunosCursoAbandonado(PainelFiltroDto filtro) {
        filtro.setAndamento(StatusAndamentoCursoEnum.ABANDONO.getCodigo());
        DynamicParameters parameters = getParametros(filtro);
        Integer count = mapper.toInteger(inscricaoCursoRepository.findOneNative("alunos-abandono-count", parameters));
        PageableRespDto<AlunoInscricaoRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());
        List<AlunoInscricaoRespDto> itens = mapper.toAlunoCursoAbandonadoItemList(inscricaoCursoRepository.findNative("alunos-abandono-paginado", parameters));
        for (AlunoInscricaoRespDto item : itens) {
            item.setCpf(StringUtil.mascararCpf(item.getCpf()));
        }
        pageMap.setContent(itens);

        return pageMap;
    }

    public PageableRespDto<CancelamentoRespDto> pesquisarCancelado(PainelFiltroDto filtro) {
        DynamicParameters parameters = getParametros(filtro);
        filtro.setAndamento(StatusAndamentoCursoEnum.CANCELADO.getCodigo());
        Integer count = mapper.toInteger(inscricaoCursoRepository.findOneNative("cancelados-count", parameters));
        PageableRespDto<CancelamentoRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());
        List<CancelamentoRespDto> itens = mapper.toCanceladoItemList(inscricaoCursoRepository.findNative("cancelados-paginado", parameters));

        for (CancelamentoRespDto dto : itens) {
            dto.setCpf(StringUtil.mascararCpf(dto.getCpf()));
            dto.setDescricaoCancelamento(MotivoCancelamentoEnum.forValue(dto.getMotivoCancelamento()).getDescricao());
        }

        for (CancelamentoRespDto item : itens) {
            item.setCpf(StringUtil.mascararCpf(item.getCpf()));
        }

        pageMap.setContent(itens);

        return pageMap;
    }

    public List<CancelamentoRespDto> pesquisarCanceladoList(PainelFiltroDto filtro) throws ApplicationException {
        UsuarioSessaoDto user = usuarioSessaoService.obterUsuario();

        if (user == null || !user.isAdministrador() || !user.isInstrutor()) {
            throw new NegocioException(MessageKeyEnum.MSG214);
        }

        DynamicParameters parameters = getParametros(filtro);

        if (user.isInstrutor()) {
            parameters.append("idInstrutor", user.getIdConta());
        }

        List<CancelamentoRespDto> itens = mapper.toCanceladoItemList(inscricaoCursoRepository.findNative("cancelados-list", parameters));

        for (CancelamentoRespDto dto : itens) {
            dto.setDescricaoCancelamento(MotivoCancelamentoEnum.forValue(dto.getMotivoCancelamento()).getDescricao());
        }

        return itens;
    }

    public DynamicParameters getParametros(PainelFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();

        parameters.append("ano", filtro.getAno());
        parameters.append("motivo", filtro.getMotivoCancelamento());
        parameters.append("curso", filtro.getCurso());
        parameters.append("trilha", filtro.getTrilha());
        parameters.append("conta", filtro.getConta());
        parameters.append("idade", filtro.getIdade());
        parameters.append("genero", filtro.getGenero());
        parameters.appendLike("orgao", filtro.getOrgao() == null ? null : filtro.getOrgao().toUpperCase());
        parameters.append("esfera", filtro.getEsfera());
        parameters.append("poder", filtro.getPoder());
        parameters.append("uf", filtro.getUf());
        parameters.append("tempoRealizacao", filtro.getTempoRealizacao());
        parameters.append("andamento", filtro.getAndamento());
        parameters.appendLike("nomeUsuario", filtro.getNomeUsuario() == null ? null : filtro.getNomeUsuario().toUpperCase());
        parameters.append("cpf", filtro.getCpf());
        parameters.append("email", filtro.getEmail());
        parameters.appendLike("cidade", filtro.getCidade() == null ? null : filtro.getCidade().toUpperCase());
        parameters.append("codigoPais", filtro.getCodigoPais());
        parameters.append("sexo", filtro.getSexo());
        parameters.append("escolaridade", filtro.getEscolaridade());
        parameters.append("vinculo", filtro.getVinculo());
        parameters.append("ocupaFuncaoComissionada", filtro.getOcupaFuncaoComissionada());
        parameters.appendLike("funcaoComissionada", filtro.getFuncaoComissionada() == null ? null : filtro.getFuncaoComissionada().toUpperCase());
        parameters.append("dataInicioCurso", filtro.getDataInicioCurso());
        parameters.append("dataFimCurso", filtro.getDataFimCurso());
        parameters.append("idInstrutor", filtro.getIdInstrutor());
        parameters.append("cargaHoraria", filtro.getCargaHoraria());

        if (filtro.getStatusTurma() != null) {
            List<Integer> status = new ArrayList<>(
                    Arrays.asList(0, 1, 2)
            );
            if (status.contains(filtro.getStatusTurma())) {
                parameters.append("statusTurma", filtro.getStatusTurma());
            } else {
                parameters.append("turmaCompleta", 1);
            }
        }

        return parameters;
    }

    public Boolean temCursoSuspensoPorAbandono(Long idConta, Long idCurso) throws NegocioException {
        InscricaoCursoEntity inscricaoCursoEntity = obterUltimaInscricaoSuspensa(idConta, idCurso);
        return (inscricaoCursoEntity != null);
    }

    private InscricaoCursoEntity obterUltimaInscricaoSuspensa(Long idConta, Long idCurso) {
        return inscricaoCursoRepository.temCursoSuspensoPorAbandono(idConta, idCurso);
    }
}
