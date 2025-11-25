package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.turma.TurmaReqDto;
import br.gov.rj.pcapacitacao.model.dto.turma.TurmaRespDto;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import br.gov.rj.pcapacitacao.model.mapper.TurmaMapper;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.TurmaRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Data
public class TurmaService {
    private TurmaRepository repository;
    private CursoRepository cursoRepository;
    private TurmaMapper mapper;

    @Transactional(rollbackFor = Exception.class)
    public TurmaRespDto incluir(Long idCurso, @Valid TurmaReqDto request) throws ApplicationException {
        if (request.getIdCurso() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        if (idCurso.compareTo(request.getIdCurso()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        CursoEntity cursoEntity = cursoRepository.findById(request.getIdCurso()).orElseThrow(RecursoNaoEncontradoException::new);

        TurmaEntity entity = mapper.toEntity(request);
        entity.setCurso(cursoEntity);

        return mapper.toDto(repository.save(entity));
    }

    public TurmaRespDto obter(Long idCurso, Long idTurma) throws RecursoNaoEncontradoException {
        cursoRepository.findById(idCurso).orElseThrow(RecursoNaoEncontradoException::new);
        TurmaEntity entityTurma = repository.findById(idTurma).orElseThrow(RecursoNaoEncontradoException::new);

        return mapper.toDto(entityTurma);
    }

    public void deletar(Long id, Long idTurma) throws RecursoNaoEncontradoException {
        cursoRepository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        TurmaEntity entityTurma = repository.findById(idTurma).orElseThrow(RecursoNaoEncontradoException::new);

        //TODO verificar se podemos excluir uma turma que tenha inscrições...
        repository.delete(entityTurma);
    }

    public TurmaRespDto alterar(Long idCurso, Long idTurma, @Valid TurmaReqDto request) throws ApplicationException {
        validarIdCursoIdTurmaRequestPath(idCurso, idTurma, request);
        TurmaEntity entityTurma = repository.findById(idTurma).orElseThrow(RecursoNaoEncontradoException::new);

        mapper.updateEntityFromDto(entityTurma, request);
        repository.save(entityTurma);

        return mapper.toDto(entityTurma);
    }

    private void validarIdCursoIdTurmaRequestPath(Long idCurso, Long idTurma, TurmaReqDto request) throws NegocioException, RecursoNaoEncontradoException {
        if (request.getIdCurso() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        if (idCurso.compareTo(request.getIdCurso()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        if (request.getIdTurma() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }
        if (idTurma.compareTo(request.getIdTurma()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        cursoRepository.findById(idCurso).orElseThrow(RecursoNaoEncontradoException::new);
    }
}
