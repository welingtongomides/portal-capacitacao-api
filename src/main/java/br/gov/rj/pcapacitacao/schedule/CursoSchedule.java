package br.gov.rj.pcapacitacao.schedule;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.rj.pcapacitacao.repository.CursoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@Service
@AllArgsConstructor
public class CursoSchedule {

    @Autowired
    private CursoRepository cursoRepository;


    private static final Logger logger = LoggerFactory.getLogger(CursoSchedule.class);

    /**
     * Este SCHEDULE é responsável por suspender os cursos que foram abandonados.
     *
     */
    @Scheduled(cron = "${schedule.curso.cron}")
    @Transactional
    public void suspendeCursoAbandonado() {
        logger.info("### Suspendendo cursos abandonados");
        cursoRepository.suspenderCursoAbandonado();
    }

}
