package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.aula.AulaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.aula.AulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.aula.AulaRespDto;
import br.gov.rj.pcapacitacao.service.AulaService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/aulas")
@Data
public class AulaController {

    @Autowired
    private AulaService service;

    @GetMapping("/modulo/{idModulo}")
    public ResponseEntity<PageableRespDto<AulaRespDto>> obterAulasModulo(
            @PathVariable("idModulo") Long idModulo, AulaFiltroDto filtro) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obterAulasModulo(idModulo, filtro));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AulaRespDto> obter(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obter(id));
    }

    @PostMapping
    public ResponseEntity<AulaRespDto> incluir(@Valid @RequestBody AulaReqDto request) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.incluir(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AulaRespDto> alterar(@PathVariable("id") Long id,
                                               @Valid @RequestBody AulaReqDto request) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(service.alterar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        service.deletar(id);
        return ResponseEntity.ok().build();
    }
}
