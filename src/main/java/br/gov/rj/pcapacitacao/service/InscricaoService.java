package br.gov.rj.pcapacitacao.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.aula.AulaRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AnaliseInscricaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AndamentoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AvaliacaoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.CancelamentoInscricaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ContaTurmaReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoAulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricoesReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ItemAnaliseInscricaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ItemProgressoDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ProgressoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.TurmaContasReqDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.model.entity.AndamentoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.AulaEntity;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.NumeroInscricaoEntity;
import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import br.gov.rj.pcapacitacao.model.enums.MotivoCancelamentoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusInscricaoCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoInscricaoCursoEnum;
import br.gov.rj.pcapacitacao.model.mapper.AulaMapper;
import br.gov.rj.pcapacitacao.model.mapper.InscricaoCursoMapper;
import br.gov.rj.pcapacitacao.model.mapper.ModuloMapper;
import br.gov.rj.pcapacitacao.repository.AndamentoCursoRepository;
import br.gov.rj.pcapacitacao.repository.AulaRepository;
import br.gov.rj.pcapacitacao.repository.AvaliacaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import br.gov.rj.pcapacitacao.repository.NumeroInscricaoRepository;
import br.gov.rj.pcapacitacao.repository.TurmaRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class InscricaoService {
    private MailService mailService;
    private InscricaoCursoRepository inscricaoCursoRepository;
    private ContaRepository contaRepository;
    private TurmaRepository turmaRepository;
    private InscricaoCursoMapper mapper;
    private ModuloMapper moduloMapper;
    private NumeroInscricaoRepository numeroInscricaoRepository;
    private CursoRepository cursoRepository;
    private UsuarioSessaoService usuarioSessaoService;
    private AndamentoCursoRepository andamentoCursoRepository;
    private AulaRepository aulaEntityRepository;
    private ModuloRepository moduloEntityRepository;
    private AulaMapper aulaMapper;
    private AvaliacaoCursoRepository avaliacaoCursoRepository;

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

    private String obterTextoReprovação(String curso, String link) {
        StringBuilder sb = new StringBuilder();

        sb.append("Prezado(a) aluno(a),\n\n");
        sb.append("Sua inscrição no curso %s da EGesperj foi rejeitada. \n\n");

        sb.append("Atenciosamente,\n\n");
        sb.append("Escola de Gestão de Pessoas do Estado do Rio de Janeiro");
        String result = String.format(sb.toString(), curso, link);

        return result;
    }

    public List<ContaTurmaReqDto> obterInscricaoExistente(InscricoesReqDto contas) {
        InscricaoCursoEntity entity;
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
        TurmaEntity turma = turmaRepository.findById(idTurma).orElseThrow(() -> new RecursoNaoEncontradoException());
        ContaEntity conta = contaRepository.findById(idConta).orElseThrow(() -> new RecursoNaoEncontradoException());

        // não permite inscrição se já está inscrito no curso
        List<InscricaoCursoEntity> lista = inscricaoCursoRepository.obterInscricoesByContaCurso(idConta, turma.getIdTurma());

        if (lista != null && !lista.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG205);
        }

        // verifica número de vagas
        Integer vagas = turma.getCurso().getQuantidadeVagas();
        if (vagas == null || vagas == 0) {
            throw new NegocioException(MessageKeyEnum.MSG206);
        }

        // diminui o número de vagas disponíveis
        vagas--;
        CursoEntity curso = turma.getCurso();
        curso.setQuantidadeVagas(vagas);
        curso = cursoRepository.save(curso);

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

        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
        UsuarioSessaoDto usuario = usuarioSessaoService.obterUsuario();

        inscricao.setDtCancelamento(LocalDateTime.now());
        inscricao.setStatusInscricao(StatusInscricaoCursoEnum.CANCELADA);
        inscricao.setMotivoCancelamento(MotivoCancelamentoEnum.OUTRO);
        inscricao.setCancelamentoAdm(Boolean.TRUE);

        ContaEntity conta = contaRepository.findById(usuario.getIdConta()).orElseThrow(() -> new RecursoNaoEncontradoException());
        inscricao.setContaAdm(conta);

        inscricaoCursoRepository.save(inscricao);

        disponibilizarVaga(inscricao.getTurma().getCurso());

        return mapper.toDto(inscricao);
    }

    private void disponibilizarVaga(CursoEntity curso) {
        Integer vagas = curso.getQuantidadeVagas();
        vagas++;
        curso.setQuantidadeVagas(vagas);
        cursoRepository.save(curso);
    }

    @Transactional
    public InscricaoCursoRespDto cancelar(Long id, CancelamentoInscricaoReqDto cancelamento) throws NegocioException, RecursoNaoEncontradoException {
        if (!id.equals(cancelamento.getId())) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());

        LocalDateTime dtInicioCancelamento = inscricao.getDataInscricao().plusDays(5);
        LocalDateTime dtAtual = LocalDateTime.now();

        if (dtInicioCancelamento.isBefore(dtAtual)) {
            throw new NegocioException(MessageKeyEnum.MSG209);
        }

        if (!(
                inscricao.getStatusInscricao().equals(StatusInscricaoCursoEnum.PENDENTE)
                || inscricao.getStatusInscricao().equals(StatusInscricaoCursoEnum.APROVADA)
            )
        ) {

        }

        inscricao.setDtCancelamento(dtAtual);
        inscricao.setStatusInscricao(StatusInscricaoCursoEnum.CANCELADA);
        inscricao.setMotivoCancelamento(cancelamento.getMotivoCancelamento());
        inscricao.setCancelamentoAdm(Boolean.FALSE);

        inscricaoCursoRepository.save(inscricao);

        disponibilizarVaga(inscricao.getTurma().getCurso());

        return mapper.toDto(inscricao);
    }

    @Transactional
    public String obterNumeroInscricao(Integer nuAno) {
        Optional op = numeroInscricaoRepository.findById(nuAno.toString());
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

        if (usuario != null && usuario.isAluno()) {
            parameters.append("conta", usuario.getIdConta());
        }

        // TODO categorias, progresso, andamentos
        Integer count = mapper.toInteger(inscricaoCursoRepository.findOneNative("inscricao-paginado-count", parameters));

        PageableRespDto<InscricaoItemListRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<InscricaoItemListRespDto> itens = mapper.toMapItemList(inscricaoCursoRepository.findNative("inscricao-paginado", parameters));
        ProgressoCursoRespDto progresso;
        for (InscricaoItemListRespDto dto : itens) {
            progresso = obterProgressoCurso(dto.getId());
            dto.setProgresso(progresso.getPercentProgresso());
        }
        pageMap.setContent(itens);

        return pageMap;
    }

    @Transactional
    public void aprovarInscricao(AnaliseInscricaoReqDto dto) throws NegocioException, RecursoNaoEncontradoException {
        for (ItemAnaliseInscricaoReqDto item : dto.getItens()) {
            InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(item.getId()).orElseThrow(() -> new RecursoNaoEncontradoException());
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
            InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(id.getId()).orElseThrow(() -> new RecursoNaoEncontradoException());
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

    @Transactional( propagation = Propagation.REQUIRED )
    public void incluirLote(TurmaContasReqDto dto) throws RecursoNaoEncontradoException, NegocioException, ApplicationException {
        UsuarioSessaoDto usuario = usuarioSessaoService.obterUsuario();

        ContaEntity conta = contaRepository.findById(usuario.getIdConta()).orElseThrow(RecursoNaoEncontradoException::new);

        if (dto.getContas() == null || dto.getContas().isEmpty()) {
            throw new NegocioException(MessageKeyEnum.PARAM_INVALIDO);
        }

        for (Long id : dto.getContas()) {
            incluir(id, dto.getIdTurma(), conta);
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
    public void registrarAula(Long id, InscricaoAulaReqDto dto) throws RecursoNaoEncontradoException, NegocioException {
        if (id.compareTo(dto.getIdInscricao()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(dto.getIdInscricao()).orElseThrow(RecursoNaoEncontradoException::new);
        AulaEntity aula = aulaEntityRepository.findById(dto.getIdAula()).orElseThrow(RecursoNaoEncontradoException::new);
        AndamentoCursoEntity andamento = andamentoCursoRepository.findByInscricaoAndAula(dto.getIdInscricao(), dto.getIdAula());

        if (andamento != null) {
            andamentoCursoRepository.delete(andamento);
            return;
        }

        andamento = new AndamentoCursoEntity();
        andamento.setDataAndamento(LocalDate.now());
        andamento.setInscricaoCurso(inscricao);
        andamento.setAula(aula);

        andamento = andamentoCursoRepository.save(andamento);
        inscricao.setIdUltimoAndamento(andamento.getId());
        inscricaoCursoRepository.save(inscricao);
    }

    public Boolean obterCertificadoHabilitado(Long idInscricao) throws RecursoNaoEncontradoException {
        ProgressoCursoRespDto dto = obterProgressoCurso(idInscricao);
        return dto.getPercentProgresso() >= 70.0;
    }

    public Boolean obterCancelamentoHabilitado(Long idInscricao) throws RecursoNaoEncontradoException {
        ProgressoCursoRespDto dto = obterProgressoCurso(idInscricao);
        long diferencaDias = Math.abs(ChronoUnit.DAYS.between(dto.getDataInscricao(), LocalDateTime.now()));
        return (!dto.getStatusCurso().equals(StatusAndamentoCursoEnum.CONCLUIDO))
                && (diferencaDias >= 5)
                && (dto.getQuantAvaliacaoRealizada() == 0);
    }

    public Boolean obterCursoAbandonado(Long id) throws RecursoNaoEncontradoException {
        ProgressoCursoRespDto dto = obterProgressoCurso(id);
        if (!dto.getStatusCurso().equals(StatusAndamentoCursoEnum.EMANDAMENTO)) {
            return Boolean.FALSE;
        }
        boolean turmaFinalizada = dto.getDataTerminoCurso().isBefore(LocalDate.now());
        boolean avaliacoesConcluidas = dto.getQtAvaliacaoPrevista().compareTo(dto.getQtAvaliacaoRealizada()) != 0;
        return turmaFinalizada && avaliacoesConcluidas;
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
        dto.setId(idInscricao);
        dto.setPercentProgresso(result);
        dto.setQuantAvaliacaoRealizada(itens.get(0).getQtAvaliacaoRealizada());
        dto.setStatusCurso(entity.getStatusAndamento());
        dto.setDataInscricao(entity.getDataInscricao().toLocalDate());
        dto.setDataTerminoCurso(entity.getTurma().getDataFimTurma());
        dto.setQtAvaliacaoPrevista(itens.get(0).getQtAvaliacaoPrevista());

        return dto;
    }

    public List<AulaRespDto> obterAulas(Long id, Long idModulo) throws RecursoNaoEncontradoException {
        List<Object[]> aulas = aulaEntityRepository.findByInscricaoModulo(id, idModulo);

        if (aulas == null || aulas.isEmpty()) {
            throw new RecursoNaoEncontradoException();
        }

        List<AulaRespDto> result = new ArrayList<>();
        AulaRespDto dto;

        for (Object[] item : aulas) {
            dto = new AulaRespDto();
            dto.setId(((BigDecimal) item[0]).longValue());
            dto.setTitulo((String) item[1]);
            if (item[2] != null) {
                dto.setIdAndamento(((BigDecimal) item[2]).longValue());
            }
            result.add(dto);
        }

        return result;
    }

    public List<AvaliacaoCursoRespDto> obterAvaliacoes(Long id, Long idModulo) throws RecursoNaoEncontradoException {
        List<Object[]> aulas = avaliacaoCursoRepository.findByInscricaoModulo(id, idModulo);

        if (aulas == null || aulas.isEmpty()) {
            throw new RecursoNaoEncontradoException();
        }

        List<AvaliacaoCursoRespDto> result = new ArrayList<>();
        AvaliacaoCursoRespDto dto;

        for (Object[] item : aulas) {
            dto = new AvaliacaoCursoRespDto();
            dto.setId(((BigDecimal) item[0]).longValue());
            dto.setNome((String) item[1]);
            dto.setQuantTentativas(Integer.valueOf(item[2].toString()));
            if (item[3] != null) {
                dto.setIdAndamento(((BigDecimal) item[3]).longValue());
            }
            result.add(dto);
        }

        return result;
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
}
