package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosReqDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosRespDto;
import br.gov.rj.pcapacitacao.service.QuemSomosService;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/quem-somos")
@RequiredArgsConstructor
@Data
@RestController
public class QuemSomosController {

    private final QuemSomosService service;

    @GetMapping(path = "/paginado", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PageableRespDto<QuemSomosDto>> pesquisar(
            @RequestParam(name = "pageNumber", defaultValue = "1") Integer pageNumber,
            @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(name = "titulo", required = false) String titulo,
            @RequestParam(name = "descricao", required = false) String descricao,
            @RequestParam(name = "publicado", required = false) Boolean publicado
    ) {
        return ResponseEntity.ok(service.pesquisar(pageNumber, pageSize, titulo, descricao, publicado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuemSomosRespDto> pesquisarPorId(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.pesquisarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        service.deletar(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/publico")
    public ResponseEntity<List<QuemSomosRespDto>> pesquisarQuemSomosPublico() throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.pesquisarQuemSomosPublico());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<QuemSomosRespDto> salvar(@RequestBody @Valid QuemSomosReqDto quemSomosReqDto) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(quemSomosReqDto));
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<QuemSomosRespDto> atualizar(@RequestBody @Valid QuemSomosReqDto quemSomosReqDto) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(service.atualizar(quemSomosReqDto));
    }

}
