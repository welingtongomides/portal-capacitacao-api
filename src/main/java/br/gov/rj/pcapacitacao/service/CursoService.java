package br.gov.rj.pcapacitacao.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.CursoTipologiaRespDto;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoReqDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.mapper.CursoMapper;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class CursoService {
    private CursoRepository cursoRepository;
    private CursoMapper mapper;
    private ArquivoService arquivoService;

    public List<CursoTipologiaRespDto> obterCursoPorTipologia(Long id) {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("id", id);
        return mapper.toCursoTipologiaList(cursoRepository.findNative("curso-tipologia-list", parameters));

    }

    @Transactional(rollbackFor = Exception.class)
    public CursoRespDto incluir(@Valid CursoReqDto request) throws ApplicationException {

        ArquivoEntity arquivoEntity = arquivoService.confirmaArquivoUpload(request.getIdArquivoImagemCapa());

        CursoEntity entity = mapper.toEntity(request);
        entity.setArquivoImagemCapa(arquivoEntity);

        return mapper.toDto(cursoRepository.save(entity));
    }

    public CursoRespDto alterar(@Valid CursoReqDto request) throws ApplicationException {

        if (request.getId() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        CursoEntity entity = cursoRepository.findById(request.getId()).orElseThrow(RecursoNaoEncontradoException::new);
        Long idArquivoOriginal = entity.getArquivoImagemCapa().getId();

        //se trocou o arquivo, então atribui o novo e exclui o original.
        if (!idArquivoOriginal.equals(request.getIdArquivoImagemCapa())) {
            ArquivoEntity arquivoRespDto = arquivoService.obterArquivoEntidade(request.getIdArquivoImagemCapa());
            entity.setArquivoImagemCapa(arquivoRespDto);
            arquivoService.excluirArquivo(idArquivoOriginal);
        }

        mapper.updateEntityFromDto(entity, request);
        CursoEntity response = cursoRepository.save(entity);


        return mapper.toDto(response);
    }

    public PageableRespDto<CursoRespDto> pesquisar(Integer pageNumber, Integer pageSize, String titulo,
                                                   Integer status, Integer modalidade, Boolean publicado) {

        DynamicParameters parameters = DynamicParameters.get();
        parameters.appendLike("titulo", titulo == null ? null : titulo.toUpperCase());
        parameters.append("modalidade", modalidade);
        parameters.append("status", status);

        if (publicado != null) {
            parameters.appendSimNao("publicado", publicado);
        }

        Integer count = mapper.toInteger(cursoRepository.findOneNative("cursos-paginado-count", parameters));

        PageableRespDto<CursoRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, pageNumber, pageSize);

        List<CursoRespDto> itens = mapper.toMapNativeCursos(cursoRepository.findNative("cursos-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }

    public CursoRespDto obter(Long id) throws RecursoNaoEncontradoException {
        CursoEntity entity = cursoRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        return mapper.toDto(entity);
    }

    public void deletar(Long id) throws RecursoNaoEncontradoException {
        CursoEntity entity = cursoRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        cursoRepository.delete(entity);
    }
}
