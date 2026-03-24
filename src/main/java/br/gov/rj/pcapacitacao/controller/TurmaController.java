package br.gov.rj.pcapacitacao.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.turma.TurmaReqDto;
import br.gov.rj.pcapacitacao.model.dto.turma.TurmaRespDto;
import br.gov.rj.pcapacitacao.service.TurmaService;
import jakarta.validation.Valid;
import lombok.Data;


@RestController
@RequestMapping("/turmas")
@Data
public class TurmaController {

    @Autowired
    private TurmaService service;

    @GetMapping("/{id}")
    public ResponseEntity<TurmaRespDto> obter(
            @PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obter(id));
    }

    @GetMapping("/curso/{idCurso}")
    public ResponseEntity<List<TurmaRespDto>> obterTurmasCursos(@PathVariable("idCurso") Long idCurso,
                                                                @RequestParam(required = false) Integer statusTurma) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obterTurmas(idCurso, statusTurma));
    }

    @PostMapping
    public ResponseEntity<TurmaRespDto> incluir(
            @Valid @RequestBody TurmaReqDto request) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.incluir(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TurmaRespDto> alterar(
            @PathVariable("id") Long id,
            @Valid @RequestBody TurmaReqDto request) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(service.alterar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable("id") Long id) throws RecursoNaoEncontradoException, NegocioException {
        service.deletar(id);
        return ResponseEntity.ok().build();
    }
}
