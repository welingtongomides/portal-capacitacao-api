package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoTurmaRespDto;
import br.gov.rj.pcapacitacao.service.InscricaoService;
import br.gov.rj.pcapacitacao.service.MailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inscricoes")
public class InscricaoController {
    private InscricaoService inscricaoService;
    @PostMapping("/{idconta}/{idturma}")
    public ResponseEntity<InscricaoTurmaRespDto> incluir(@PathVariable("idconta") Long idConta, @PathVariable("idturma") Long idTurma) throws ApplicationException {
        return ResponseEntity.ok(inscricaoService.incluir(idConta, idTurma));
    }
}
