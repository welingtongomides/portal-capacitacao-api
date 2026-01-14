package br.gov.rj.pcapacitacao.service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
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
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

        Integer count = mapper.toInteger(feedbackCursoRepository.findOneNative("comentarios-count", parameters));
        PageableRespDto<ComentarioRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());
        List<ComentarioRespDto> itens = mapper.toComentarioItemResp(feedbackCursoRepository.findNative("comentarios-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }

    public TotalComentarioRespDto pesquisarTotalComentarios() {
        TotalComentarioRespDto dto = new TotalComentarioRespDto();
        Optional<Long> max = feedbackCursoRepository.getCountComentario();
        dto.setTotal(max.orElse(null));
        ComentarioRespDto item = mapper.toComentarioResp(feedbackCursoRepository.findOneNative("ultimo-comentario", DynamicParameters.get()));
        dto.setComentario(item);
        return dto;
    }

    public ComentarioRespDto obter(Long id) throws RecursoNaoEncontradoException {
        FeedbackCursoEntity feedbackCurso = feedbackCursoRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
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
}
