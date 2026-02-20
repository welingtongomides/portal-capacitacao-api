package br.gov.rj.pcapacitacao.schedule;

import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;
import br.gov.rj.pcapacitacao.model.mapper.ArquivoMapper;
import br.gov.rj.pcapacitacao.repository.ArquivoRepository;
import br.gov.rj.pcapacitacao.repository.TurmaRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Service
@AllArgsConstructor
public class TurmaSchedule {

    @Autowired
    private TurmaRepository turmaRepository;

    private static final Integer QTD_DIAS_ARQUIVOS_TEMPORARIOS_ARMAZENADOS = 1;

    private static final Logger logger = LoggerFactory.getLogger(TurmaSchedule.class);

    /**
     * Este SCHEDULE é responsável por atualizar o status das turmas olhando sempre  a data atual e a data de inicio da turma.
     *
     */
    @Scheduled(cron = "${schedule.turma.cron}")
    @Transactional
    public void atualizaStatusTurmas() {
        LocalDate amanha = LocalDate.now().plusDays(1);
        logger.info("### Atualizando status das turmas a partir da data de inicio");
        turmaRepository.buscaTurmasAIniciar(
                StatusTurmaEnum.EM_BREVE,
                StatusTurmaEnum.ABERTO,
                amanha
        );
    }

}
