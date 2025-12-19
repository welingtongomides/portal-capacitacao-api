package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvaliacaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvaliacaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvalicaoesFiltroDto;
import br.gov.rj.pcapacitacao.service.AvaliacaoService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.ResponseEntity.ok;


@RestController
@RequestMapping("/avaliacoes")
@Data
public class AvaliacoesController {

    @Autowired
    private final AvaliacaoService service;

    @PostMapping
    public ResponseEntity<AvaliacaoRespDto> incluir(@Valid @RequestBody AvaliacaoReqDto dto) throws ApplicationException {
        return ok(service.incluir(dto));
    }

    @GetMapping("/modulo/{idModulo}")
    public ResponseEntity<PageableRespDto<AvaliacaoRespDto>> obterAvaliacoesModulo(@PathVariable("idModulo") Long idModulo,
                                                                                   AvalicaoesFiltroDto filtro) throws RecursoNaoEncontradoException {
        return ok(service.obterAvaliacoesModulo(idModulo, filtro));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<AvaliacaoRespDto> obter(@PathVariable("id") Long id) throws ApplicationException {
        return ok(service.obter(id));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> remover(@PathVariable("id") Long id) throws ApplicationException {
        service.excluir(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("{id}")
    public ResponseEntity<AvaliacaoRespDto> alterar(@PathVariable("id") Long id, @Valid @RequestBody AvaliacaoReqDto dto) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(service.alterar(id, dto));
    }

}
