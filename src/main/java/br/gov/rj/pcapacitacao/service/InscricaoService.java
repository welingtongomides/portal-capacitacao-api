package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoTurmaRespDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Data
public class InscricaoService {
    private MailService mailService;

    public InscricaoTurmaRespDto incluir(Long idConta, Long idTurma) throws ApplicationException {
        mailService.enviarEmail("fenix@tarea.local", "jaime.oliveira@tarea.com.br", "Confirmacao", "Inscrição efetuada");
        InscricaoTurmaRespDto dto = new InscricaoTurmaRespDto();
        dto.setId(1L);
        return dto;
    }

}
