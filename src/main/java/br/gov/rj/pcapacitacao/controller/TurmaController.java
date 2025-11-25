package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.turma.TurmaReqDto;
import br.gov.rj.pcapacitacao.model.dto.turma.TurmaRespDto;
import br.gov.rj.pcapacitacao.service.TurmaService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/cursos/{idCurso}/turmas")
@Data
public class TurmaController {

    @Autowired
    private TurmaService service;

    @GetMapping("/{idTurma}")
    public ResponseEntity<TurmaRespDto> obter(@PathVariable("idCurso") Long idCurso,
                                              @PathVariable("idTurma") Long idTurma) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obter(idCurso, idTurma));
    }

    @PostMapping
    public ResponseEntity<TurmaRespDto> incluir(@PathVariable("idCurso") Long idCurso,
                                                @Valid @RequestBody TurmaReqDto request) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.incluir(idCurso, request));
    }

    @PutMapping("/{idTurma}")
    public ResponseEntity<TurmaRespDto> alterar(@PathVariable("idCurso") Long idCurso,
                                                @PathVariable("idTurma") Long idTurma,
                                                @Valid @RequestBody TurmaReqDto request) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(service.alterar(idCurso, idTurma, request));
    }

    @DeleteMapping("/{idTurma}")
    public ResponseEntity<Void> deletar(@PathVariable("idCurso") Long idCurso,
                                        @PathVariable("idTurma") Long idTurma) throws RecursoNaoEncontradoException {
        service.deletar(idCurso, idTurma);
        return ResponseEntity.ok().build();
    }
}
