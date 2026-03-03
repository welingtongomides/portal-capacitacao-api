package br.gov.rj.pcapacitacao.service;

import java.util.List;
import java.util.Optional;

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

        String sqlCountValue;
        String sqlListValue;

        if (filtro.getIdInstrutor() != null) {
            parameters.append("idInstrutor", filtro.getIdInstrutor());
            sqlCountValue = "comentarios-instrutor-count";
            sqlListValue = "comentarios-instrutor-paginado";
        } else {
            sqlCountValue = "comentarios-count";
            sqlListValue = "comentarios-paginado";
        }

        Integer count = mapper.toInteger(feedbackCursoRepository.findOneNative(sqlCountValue, parameters));
        PageableRespDto<ComentarioRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());
        List<ComentarioRespDto> itens = mapper.toComentarioItemResp(feedbackCursoRepository.findNative(sqlListValue, parameters));

        pageMap.setContent(itens);

        return pageMap;
    }



    public PageableRespDto<ComentarioRespDto> pesquisarComentariosInstrutor(ComentarioFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();

        parameters.append("dataInicio", filtro.getDataInicio());
        parameters.append("dataFim", filtro.getDataFim());
        parameters.append("nota", filtro.getValorNota());
        parameters.append("idInstrutor", filtro.getIdInstrutor());

        Integer count = mapper.toInteger(feedbackCursoRepository.findOneNative("comentarios-count", parameters));
        PageableRespDto<ComentarioRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());
        List<ComentarioRespDto> itens = mapper.toComentarioItemResp(feedbackCursoRepository.findNative("comentarios-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }

    public TotalComentarioRespDto pesquisarTotalComentarios() {
        DynamicParameters parameters = DynamicParameters.get();

        TotalComentarioRespDto dto = new TotalComentarioRespDto();
        Optional<Long> max = feedbackCursoRepository.getCountComentario();
        dto.setTotal(max.orElse(null));

        if (dto.getTotal() != null && dto.getTotal() > 0) {
            ComentarioRespDto item = mapper.toComentarioResp(feedbackCursoRepository.findOneNative("ultimo-comentario", parameters));
            dto.setComentario(item);
        }

        return dto;
    }

    public TotalComentarioRespDto pesquisarTotalComentariosInstrutor(Long id) throws ApplicationException {
        DynamicParameters parameters = DynamicParameters.get();

        if (id == null) {
            throw new NegocioException(MessageKeyEnum.PARAM_INVALIDO);
        }

        parameters = parameters.append("idInstrutor", id);

        TotalComentarioRespDto dto = new TotalComentarioRespDto();
        Optional<Long> max = feedbackCursoRepository.getCountComentarioByInstrutor(id);
        dto.setTotal(max.orElse(null));

        if (dto.getTotal() != null && dto.getTotal() > 0) {
            ComentarioRespDto item = mapper.toComentarioResp(feedbackCursoRepository.findOneNative("ultimo-comentario-instrutor", parameters));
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
//        if (!isComentarioAnonimo) {
            dto.setCpf(conta.getCpf());
//        }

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
