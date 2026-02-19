package br.gov.rj.pcapacitacao.schedule;

import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;
import br.gov.rj.pcapacitacao.repository.ArquivoRepository;
import br.gov.rj.pcapacitacao.repository.TurmaRepository;
import br.gov.rj.pcapacitacao.service.QuemSomosService;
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

@Data
@Service
@AllArgsConstructor
public class ArquivoSchedule {

    @Autowired
    private ArquivoRepository repository;

    private static final Logger logger = LoggerFactory.getLogger(ArquivoSchedule.class);

    private static final Integer QTD_DIAS_ARQUIVOS_TEMPORARIOS_ARMAZENADOS = 1;

    /**
     * Este SCHEDULE é responsável por limpar os arquivos temporários da tabela de arquivos.
     * Executa todos os dias à meia-noite (00:00)
     */
    @Scheduled(cron = "${schedule.arquivo.cron}")
    @Transactional
    public void limpaArquivosTemporarios() {
        LocalDateTime dataLimite = LocalDateTime.now().minusDays(QTD_DIAS_ARQUIVOS_TEMPORARIOS_ARMAZENADOS);
        logger.info("### Limpando arquivos temporários");
        repository.deletaArquivosTemporarios(dataLimite);
    }

}
