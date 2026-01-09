package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.entity.CursoContaEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.repository.CursoContaRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Data
public class CursoContaService {

    private final CursoContaRepository cursoContaRepository;

    private static final Logger logger = LoggerFactory.getLogger(CursoContaService.class);

    @Transactional(rollbackFor = Exception.class)
    public void vincularCursoContaLogada(CursoEntity curso) throws ApplicationException {

        CursoContaEntity cursoContaEntity = new  CursoContaEntity();
        cursoContaEntity.setCurso(curso);

        cursoContaRepository.save(cursoContaEntity);
    }


}
