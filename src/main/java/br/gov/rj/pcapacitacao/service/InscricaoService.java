package br.gov.rj.pcapacitacao.service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.*;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.AlunoInscricaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.painel.PainelFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.parametros.ParametroRespDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.model.entity.*;
import br.gov.rj.pcapacitacao.model.enums.*;
import br.gov.rj.pcapacitacao.model.mapper.InscricaoCursoMapper;
import br.gov.rj.pcapacitacao.repository.*;
import br.gov.rj.pcapacitacao.service.utils.DateUtils;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import br.gov.rj.pcapacitacao.service.utils.StringUtil;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@Data
public class InscricaoService {
    private static final String DIAS_CANCELAMENTO_INSCRICAO = "DIAS_CANCEL_INSCRIC";
    private static final String PERCENTUAL_CANCELAMENTO_INSCRICAO = "PERC_CANCEL_INSCRIC";
    private static final String DIAS_BLOQUEIO_INSCR = "DIAS_BLOQUEIO_INSCR";
    private MailService mailService;
    private InscricaoCursoRepository inscricaoCursoRepository;
    private ContaRepository contaRepository;
    private TurmaRepository turmaRepository;
    private InscricaoCursoMapper mapper;
    private NumeroInscricaoRepository numeroInscricaoRepository;
    private CursoRepository cursoRepository;
    private UsuarioSessaoService usuarioSessaoService;
    private FeedbackCursoRepository feedbackCursoRepository;
    private ParametroService parametroService;
    private ProgressoService progressoService;

    private final BigDecimal PERCENTUAL_MINIMO_DE_APROVACAO_AVALIACAO = BigDecimal.valueOf(0.70);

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

        if (contaadm == null) {
            // não permite inscrição se há suspensão
            InscricaoCursoEntity ultima = obterUltimaInscricaoSuspensa(idConta, curso.getId());
            if (ultima != null) {
                LocalDate novaData = ultima.getDataInscricao().toLocalDate().plusDays(curso.getPrazoConclusao() + curso.getNumDiasBloqueioInscricao() + 1);
                throw new NegocioException(MessageKeyEnum.MSG224, DateUtils.toString(novaData, "dd/MM/yyyy"));
            }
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
        List<Integer> statusList = Arrays.asList(StatusAndamentoCursoEnum.CANCELADO.getCodigo(),
                StatusAndamentoCursoEnum.CONCLUIDO.getCodigo(),
                StatusAndamentoCursoEnum.ABANDONO.getCodigo()
                );

        if (statusList.contains(inscricao.getStatusAndamento().getCodigo())) {
            return false;
        }

        LocalDateTime dataInicio = inscricao.getDataInicio();

        if (inscricao.getStatusAndamento().getCodigo().equals(StatusAndamentoCursoEnum.CONCLUIDO.getCodigo())) {}

        if (dataInicio == null) {
        	return true;
        }

        ParametroRespDto paramDto;
        LocalDateTime dtLimiteCancelamento;
        Integer prazoConclusao = inscricao.getTurma().getCurso().getPrazoConclusao();
                
        if(prazoConclusao <= 30) {
        	paramDto = parametroService.obter(DIAS_CANCELAMENTO_INSCRICAO);
        	dtLimiteCancelamento = dataInicio.plusDays(Long.valueOf(paramDto.getValor()));
        } else {
        	paramDto = parametroService.obter(PERCENTUAL_CANCELAMENTO_INSCRICAO);
        	Double parcentualCorte = Double.valueOf(paramDto.getValor());
        	Double diasParaCancelamento = Double.valueOf(prazoConclusao * (parcentualCorte/100));

        	diasParaCancelamento = Math.floor(diasParaCancelamento);
        	dtLimiteCancelamento = dataInicio.plusDays(diasParaCancelamento.longValue());
        }
        
        return LocalDateTime.now().isBefore(dtLimiteCancelamento);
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
        parameters.append("idInstrutor", filtro.getIdInstrutor());
        parameters.append("conta", usuario.getIdConta());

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
            item.setPodeCancelar(podeCancelarInscricao(item.getId()));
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

    private Long getDuracao(String horarioInicio, String horarioFim) {
        if (horarioInicio == null || horarioFim == null) {
            return null;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        LocalTime inicio = LocalTime.parse(horarioInicio, formatter);
        LocalTime fim = LocalTime.parse(horarioFim, formatter);

        return Duration.between(inicio, fim).toMinutes();
    }

    private InscricaoCursoEntity buscarInscricao(Long idInscricao) throws RecursoNaoEncontradoException {
        return inscricaoCursoRepository.findById(idInscricao)
                .orElseThrow(RecursoNaoEncontradoException::new);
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
        parameters.append("curso", filtro.getCurso());
        parameters.append("trilha", filtro.getTrilha());
        parameters.append("genero", filtro.getGenero());
        parameters.appendLike("orgao", filtro.getOrgao() == null ? null : filtro.getOrgao().toUpperCase());
        parameters.append("esfera", filtro.getEsfera());
        parameters.append("poder", filtro.getPoder());
        parameters.append("uf", filtro.getUf());
        parameters.append("cargaHoraria", filtro.getCargaHoraria());
        parameters.append("tempoRealizacao", filtro.getTempoRealizacao());
        parameters.appendLike("cidade", filtro.getCidade() == null ? null : filtro.getCidade().toUpperCase());
        parameters.append("codigoPais", filtro.getCodigoPais());
        parameters.append("escolaridade", filtro.getEscolaridade());
        parameters.append("vinculo", filtro.getVinculo());
        parameters.append("motivo", filtro.getMotivoCancelamento());
        parameters.append("statusTurma", filtro.getStatusTurma());
        parameters.append("andamento", filtro.getAndamento());
        parameters.append("ocupaFuncaoComissionada", filtro.getOcupaFuncaoComissionada());
        parameters.appendLike("funcaoComissionada", filtro.getFuncaoComissionada() == null ? null : filtro.getFuncaoComissionada().toUpperCase());
        parameters.append("conta", filtro.getConta());
        parameters.append("idade", filtro.getIdade());
        parameters.appendLike("nomeUsuario", filtro.getNomeUsuario() == null ? null : filtro.getNomeUsuario().toUpperCase());
        parameters.append("dataInicioCurso", filtro.getDataInicioCurso());
        parameters.append("dataFimCurso", filtro.getDataFimCurso());
        parameters.append("idInstrutor", filtro.getIdInstrutor());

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
