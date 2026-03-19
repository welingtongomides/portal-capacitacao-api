package br.gov.rj.pcapacitacao.service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.turma.TurmaReqDto;
import br.gov.rj.pcapacitacao.model.dto.turma.TurmaRespDto;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import br.gov.rj.pcapacitacao.model.enums.ModalidadeCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;
import br.gov.rj.pcapacitacao.model.mapper.TurmaMapper;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.TurmaRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class TurmaService {

    private InscricaoCursoRepository inscricaoCursoRepository;
    private TurmaRepository repository;
    private CursoRepository cursoRepository;
    private TurmaMapper mapper;

    @Transactional(rollbackFor = Exception.class)
    public TurmaRespDto incluir(@Valid TurmaReqDto request) throws ApplicationException {
        //precaução para envio deste campo ao salvar
        request.setId(null);

        if (request.getIdCurso() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        CursoEntity cursoEntity = cursoRepository.findById(request.getIdCurso()).orElseThrow(RecursoNaoEncontradoException::new);
        validarTurmaRequest(request, cursoEntity.getModalidade());

        TurmaEntity entity = mapper.toEntity(request);
        if (entity.getIlimitada()) {
            entity.setQuantidadeVagas(null);
        }

        entity.setCurso(cursoEntity);

        return mapper.toDto(repository.save(entity));
    }

    private void validarTurmaRequest(@Valid TurmaReqDto request, ModalidadeCursoEnum modalidadeCurso) throws NegocioException {
        boolean deveExigirDatas = modalidadeCurso == null || !ModalidadeCursoEnum.ONLINE.equals(modalidadeCurso);

        if (deveExigirDatas && request.getDataInicioTurma() == null) {
            throw new NegocioException(MessageKeyEnum.MSG301);
        }

        if (deveExigirDatas && request.getDataFimTurma() == null) {
            throw new NegocioException(MessageKeyEnum.MSG301);
        }

        //valida se data de inicio e posterior a data fim
        if (request.getDataInicioTurma() != null && request.getDataFimTurma() != null) {
            if (request.getDataInicioTurma().isAfter(request.getDataFimTurma())) {
                throw new NegocioException(MessageKeyEnum.MSG047);
            }
        }
    }

    public TurmaRespDto obter(Long idTurma) throws RecursoNaoEncontradoException {
        TurmaEntity entityTurma = repository.findById(idTurma).orElseThrow(RecursoNaoEncontradoException::new);

        return mapper.toDto(entityTurma);
    }

    public void deletar(Long idTurma) throws RecursoNaoEncontradoException, NegocioException {
        TurmaEntity entityTurma = repository.findById(idTurma).orElseThrow(RecursoNaoEncontradoException::new);

        Optional<InscricaoCursoEntity> firstByTurmaIdTurma = inscricaoCursoRepository.findFirstByTurma_IdTurma(idTurma);
        if (firstByTurmaIdTurma.isPresent()) {
            throw new NegocioException(MessageKeyEnum.MSG046);
        }

        repository.delete(entityTurma);
    }

    public TurmaRespDto alterar(Long idTurma, @Valid TurmaReqDto request) throws ApplicationException {
        validarIdCursoIdTurmaRequestPath(idTurma, request);
        CursoEntity cursoEntity = cursoRepository.findById(request.getIdCurso()).orElseThrow(RecursoNaoEncontradoException::new);
        validarTurmaRequest(request, cursoEntity.getModalidade());
        TurmaEntity entityTurma = repository.findById(idTurma).orElseThrow(RecursoNaoEncontradoException::new);

        mapper.updateEntityFromDto(entityTurma, request);

        if (entityTurma.getIlimitada()) {
            entityTurma.setQuantidadeVagas(null);
        }

        repository.save(entityTurma);

        return mapper.toDto(entityTurma);
    }

    private void validarIdCursoIdTurmaRequestPath(Long idTurma, TurmaReqDto request) throws NegocioException {
        if (request.getIdCurso() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        if (request.getId() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }
        if (idTurma.compareTo(request.getId()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }
    }

    public List<TurmaRespDto> obterTurmas(Long idCurso, Integer statusTurma) throws RecursoNaoEncontradoException {
        if (idCurso == null) {
            throw new RecursoNaoEncontradoException();
        }

        cursoRepository.findById(idCurso).orElseThrow(RecursoNaoEncontradoException::new);

        List<TurmaEntity> allByCursoId = null;

        if (Objects.isNull(statusTurma)) {
            allByCursoId = repository.findAllByCursoId(idCurso);
        } else {
            allByCursoId = repository.findAllByCursoIdAndStatusTurma(idCurso, StatusTurmaEnum.forValue(statusTurma));
        }

        return mapper.toDtoList(allByCursoId);
    }
}
