package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoTurmaRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ItemInscricaoReqDto;
import br.gov.rj.pcapacitacao.service.InscricaoService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inscricoes")
@Data
public class InscricaoController {
    @Autowired
    private InscricaoService inscricaoService;

    @PostMapping
    public ResponseEntity<InscricaoTurmaRespDto> incluir(@Valid @RequestBody ItemInscricaoReqDto dto) throws ApplicationException {
        return ResponseEntity.ok(inscricaoService.incluir(dto.getIdConta(), dto.getIdTurma()));
    }
}
