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
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloRespDto;
import br.gov.rj.pcapacitacao.service.ModuloService;
import jakarta.validation.Valid;
import lombok.Data;


@RestController
@RequestMapping("/modulos")
@Data
public class ModuloController {

    @Autowired
    private ModuloService service;

    @GetMapping("/curso/{idCurso}")
    public ResponseEntity<PageableRespDto<ModuloRespDto>> obterModulosCursos(@PathVariable("idCurso") Long idCurso,
                                                                             ModuloFiltroDto filtro) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obterModulosCursos(idCurso, filtro));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModuloRespDto> obter(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obter(id));
    }

    @PostMapping
    public ResponseEntity<ModuloRespDto> incluir(@Valid @RequestBody ModuloReqDto request) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.incluir(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModuloRespDto> alterar(@PathVariable("id") Long id,
                                                 @Valid @RequestBody ModuloReqDto request) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(service.alterar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) throws RecursoNaoEncontradoException, NegocioException {
        service.deletar(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/curso/{id}/listar")
    public ResponseEntity<List<ModuloItemRespDto>> obterModulosCurso(@PathVariable("id") Long idCurso) {
        return ResponseEntity.ok(service.obterModulosCurso(idCurso));
    }
}
