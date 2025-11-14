package br.gov.rj.pcapacitacao.service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.CursoReqDto;
import br.gov.rj.pcapacitacao.model.dto.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteRespDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosDto;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.mapper.CursoMapper;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Data
public class CursoService {
    private CursoRepository cursoRepository;
    private CursoMapper mapper;
    private ArquivoService arquivoService;

    public List<CursoRespDto> obterCursoPorTipologia(Long id) {
        return mapper.toDto(cursoRepository.findByIdTipologia(id));
    }

    public CursoRespDto incluir(@Valid CursoReqDto request) throws ApplicationException {

        CursoEntity entity = mapper.toEntity(request);
        CursoEntity cursoEntity = cursoRepository.save(entity);

        arquivoService.confirmaArquivoUpload(cursoEntity.getArquivoImagemCapa().getId());

        return mapper.toDto(cursoEntity);
    }

    public CursoRespDto alterar(@Valid CursoReqDto request) throws NegocioException, RecursoNaoEncontradoException {

        if (request.getId() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        CursoEntity entity = cursoRepository.findById(request.getId()).orElseThrow(RecursoNaoEncontradoException::new);


        return null;
    }

    public PageableRespDto<CursoRespDto> pesquisar(Integer pageNumber, Integer pageSize, String titulo,
                                                   Integer status, Integer modalidade, Boolean publicado) {

        DynamicParameters parameters = DynamicParameters.get();
        parameters.appendLike("titulo", titulo == null ? null : titulo.toUpperCase());
        parameters.appendSimNao("publicado", publicado);
        parameters.append("modalidade", modalidade);
        parameters.append("status", status);

        Integer count = mapper.toInteger(cursoRepository.findOneNative("cursos-paginado-count", parameters));

        PageableRespDto<CursoRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, pageNumber, pageSize);

        List<CursoRespDto> itens = mapper.toMapNativeCursos(cursoRepository.findNative("cursos-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }
}
