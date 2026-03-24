package br.gov.rj.pcapacitacao.schedule;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@Service
@AllArgsConstructor
public class InscricaoCursoSchedule {

    @Autowired
    private InscricaoCursoRepository inscricaoCursoRepository;


    private static final Logger logger = LoggerFactory.getLogger(InscricaoCursoSchedule.class);

    /**
     * Este SCHEDULE é responsável por suspender as incriçoes de cursos que foram abandonados.
     * Executa todos os dias à meia-noite (00:00) 
     *
     */
    @Scheduled(cron = "${schedule.inscricao.cron}")
    @Transactional
    public void suspendeCursoAbandonado() {
        logger.info("### Suspendendo cursos abandonados");
        inscricaoCursoRepository.suspenderIncricaoCursoAbandonado();
    }

}
