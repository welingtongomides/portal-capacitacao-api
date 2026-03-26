package br.gov.rj.pcapacitacao.service;

import java.util.List;
import java.util.Optional;

import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.AlunoInscricaoRespDto;
import br.gov.rj.pcapacitacao.service.utils.StringUtil;
import org.springframework.stereotype.Service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.comentario.ComentarioFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.comentario.ComentarioRespDto;
import br.gov.rj.pcapacitacao.model.dto.comentario.ResumoComentarioRespDto;
import br.gov.rj.pcapacitacao.model.dto.comentario.TotalComentarioRespDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.FeedbackCursoEntity;
import br.gov.rj.pcapacitacao.model.mapper.ComentarioMapper;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.FeedbackCursoRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class ComentarioService {
    private FeedbackCursoRepository feedbackCursoRepository;
    private CursoRepository cursoRepository;
    private ComentarioMapper mapper;

    public PageableRespDto<ComentarioRespDto> pesquisar(ComentarioFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();

        parameters.append("dataInicio", filtro.getDataInicio());
        parameters.append("dataFim", filtro.getDataFim());
        parameters.append("nota", filtro.getValorNota());
        parameters.append("idCurso", filtro.getIdIdCurso());
        parameters.append("idInstrutor", filtro.getIdInstrutor());

        Integer count = mapper.toInteger(feedbackCursoRepository.findOneNative("comentarios-count", parameters));
        PageableRespDto<ComentarioRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());
        List<ComentarioRespDto> itens = mapper.toComentarioItemResp(feedbackCursoRepository.findNative("comentarios-paginado", parameters));

        for (ComentarioRespDto item : itens) {
            item.setCpf(StringUtil.mascararCpf(item.getCpf()));
        }

        pageMap.setContent(itens);

        return pageMap;
    }

    public TotalComentarioRespDto pesquisarTotalComentarios(ComentarioFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("dataInicio", filtro.getDataInicio());
        parameters.append("dataFim", filtro.getDataFim());
        parameters.append("nota", filtro.getValorNota());
        parameters.append("idCurso", filtro.getIdIdCurso());
        parameters.append("idInstrutor", filtro.getIdInstrutor());

        TotalComentarioRespDto dto = new TotalComentarioRespDto();
        Optional<Long> max = feedbackCursoRepository.getCountComentario();
        dto.setTotal(max.orElse(null));

        if (dto.getTotal() != null && dto.getTotal() > 0) {
            ComentarioRespDto item = mapper.toComentarioResp(feedbackCursoRepository.findOneNative("ultimo-comentario", parameters));
            item.setCpf(StringUtil.mascararCpf(item.getCpf()));
            dto.setComentario(item);
        }

        return dto;
    }

    public ComentarioRespDto obter(Long id, Boolean isComentarioAnonimo) throws RecursoNaoEncontradoException {
        FeedbackCursoEntity feedbackCurso = feedbackCursoRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        CursoEntity curso = feedbackCurso.getInscricaoCurso().getTurma().getCurso();
        ContaEntity conta = feedbackCurso.getInscricaoCurso().getConta();

        ComentarioRespDto dto = mapper.toDto(feedbackCurso);

        dto.setNome(conta.getNomeUsuario());
        dto.setCpf(conta.getCpf());
        dto.setNomeCurso(curso.getTituloCurso());

        return dto;
    }

    public ResumoComentarioRespDto pesquisarResumoComentario() {
        ResumoComentarioRespDto dto = mapper.toResumoDto(feedbackCursoRepository.findOneNative("comentario-resumo", DynamicParameters.get()));
        return dto;
    }

    public ResumoComentarioRespDto pesquisarResumoComentario(Long idInstrutor) {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("idInstrutor", idInstrutor);
        ResumoComentarioRespDto dto = mapper.toResumoDto(feedbackCursoRepository.findOneNative("comentario-resumo", parameters));
        return dto;
    }
}
