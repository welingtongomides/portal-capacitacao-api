package br.gov.rj.pcapacitacao.controller;

import java.util.List;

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
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosReqDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosRespDto;
import br.gov.rj.pcapacitacao.service.QuemSomosService;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequestMapping("/quem-somos")
@RequiredArgsConstructor
@Data
@RestController
public class QuemSomosController {

    private final QuemSomosService service;

    @GetMapping(path = "/paginado")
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
    public ResponseEntity<QuemSomosRespDto> obter(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obter(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        service.deletar(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<QuemSomosRespDto>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<QuemSomosRespDto> salvar(@RequestBody @Valid QuemSomosReqDto quemSomosReqDto) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(quemSomosReqDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuemSomosRespDto> atualizar(@PathVariable("id") Long id,
                                                      @RequestBody @Valid QuemSomosReqDto quemSomosReqDto) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(service.alterar(id, quemSomosReqDto));
    }

}
