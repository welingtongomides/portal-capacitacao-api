package br.gov.rj.pcapacitacao.service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoItemTrilhaRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoReqDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoTipologiaRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoTipologiaEntity;
import br.gov.rj.pcapacitacao.model.entity.TipologiaTrilhaEntity;
import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;
import br.gov.rj.pcapacitacao.model.mapper.CursoMapper;
import br.gov.rj.pcapacitacao.model.mapper.CursoTrilhaMapper;
import br.gov.rj.pcapacitacao.repository.AulaRepository;
import br.gov.rj.pcapacitacao.repository.AvaliacaoRepository;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.CursoTipologiaRepository;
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
    private CursoRepository cursoRepository;
    private TipologiaTrilhaRepository tipologiaTrilhaRepository;
    private CursoMapper mapper;
    private ArquivoService arquivoService;
    private CursoTrilhaMapper mapperCursoTrilha;
    private final CursoContaService cursoContaService;


    public List<CursoTipologiaRespDto> obterCursoPorTipologia(Long id) {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("id", id);
        return mapper.toCursoTipologiaList(cursoRepository.findNative("cursos-tipologia-list", parameters));
    }

    public List<CursoItemTrilhaRespDto> obterCursoPorTrilha(Long id) {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("trilha", id);
        return mapperCursoTrilha.toMapItemList(cursoRepository.findNative("cursos-trilha-list", parameters));
    }

    @Transactional(rollbackFor = Exception.class)
    public CursoRespDto incluir(@Valid CursoReqDto request) throws ApplicationException {
        //precaução para envio deste campo ao salvar
        request.setId(null);

        ArquivoEntity arquivoEntity = arquivoService.confirmaArquivoUpload(request.getIdArquivoImagemCapa());
        CursoEntity entity = mapper.toEntity(request);
        entity.setArquivoImagemCapa(arquivoEntity);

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

        CursoEntity saved = cursoRepository.save(entity);

        //vincula o curso a conta logada na sessão
        cursoContaService.vincularCursoContaLogada(saved);

        return mapper.toDto(saved);
    }

    @Transactional(rollbackFor = Exception.class)
    public CursoRespDto alterar(Long id, @Valid CursoReqDto request) throws ApplicationException {

        if (request.getId() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        if (id.compareTo(request.getId()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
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
        entity.getTipologias().clear();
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

        return mapper.toDto(cursoRepository.save(entity));
    }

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

    public CursoRespDto obter(Long id) throws RecursoNaoEncontradoException {
        CursoEntity entity = cursoRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        return mapper.toDto(entity);
    }

    //TODO CA 04: O sistema deve registrar quem excluiu o curso e quando
    @Transactional(rollbackFor = Exception.class)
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
        List<TurmaEntity> turmasAbertas = turmaRepository.findAllByCursoId(cursoId, StatusTurmaEnum.ABERTO);
        long quantidadeInscricoesCurso = inscricaoCursoRepository.obterQuantidadeInscricoesCurso(turmasAbertas.stream().map(TurmaEntity::getIdTurma).collect(Collectors.toList()));
        if (quantidadeInscricoesCurso > 0) {
            throw new NegocioException(errorMessage);
        }
    }
}
