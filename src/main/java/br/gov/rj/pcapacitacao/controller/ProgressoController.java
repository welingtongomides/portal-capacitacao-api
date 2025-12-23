package br.gov.rj.pcapacitacao.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.inscricao.CancelamentoInscricaoReqDto;
import br.gov.rj.pcapacitacao.service.InscricaoService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/progresso")
@Data
public class ProgressoController {
    @Autowired
    private final InscricaoService inscricaoService;

    @PostMapping("/{id}/iniciar")
    public ResponseEntity<Void> iniciar(@PathVariable("id") Long id) {
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelar(@PathVariable("id") Long id, @Valid @RequestBody CancelamentoInscricaoReqDto cancelamento) throws ApplicationException {
        inscricaoService.cancelar(id, cancelamento);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/registraraula")
    public ResponseEntity<Void> registrarAula(@PathVariable("id") Long id) {
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/registraravaliacao")
    public ResponseEntity<Void> registrarAvaliacao(@PathVariable("id") Long id) {
        return ResponseEntity.ok().build();
    }
}
