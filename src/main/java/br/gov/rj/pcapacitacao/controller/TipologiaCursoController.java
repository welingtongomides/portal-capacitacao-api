package br.gov.rj.pcapacitacao.controller;

import static org.springframework.http.ResponseEntity.ok;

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

import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaReqDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaRespDto;
import br.gov.rj.pcapacitacao.service.TipologiaCursoService;
import jakarta.validation.Valid;
import lombok.Data;


@RestController
@RequestMapping("/tipologias")
@Data
public class TipologiaCursoController {
    @Autowired
    private final TipologiaCursoService tipologiaCursoService;

    @GetMapping("pesquisa")
    public ResponseEntity<PageableRespDto<TipologiaRespDto>> pesquisar(@Valid TipologiaFiltroDto filtro) {
        return ResponseEntity.ok(tipologiaCursoService.pesquisar(filtro));
    }

    @GetMapping(path = "/listar")
    public ResponseEntity<List<TipologiaItemListRespDto>> listar() {
        return ok(tipologiaCursoService.listar());
    }

    @GetMapping("/ultima-ordem")
    public ResponseEntity<Long> ultimaOrdem() {
        return ResponseEntity.ok(tipologiaCursoService.ultimaOrdem());
    }

    @PostMapping
    public ResponseEntity<TipologiaRespDto> incluir( @Valid @RequestBody TipologiaReqDto dto) throws NegocioException {
        return ResponseEntity.status(HttpStatus.OK).body(tipologiaCursoService.incluir(dto));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<TipologiaRespDto> alterar(@PathVariable("id") Long id, @Valid @RequestBody TipologiaReqDto dto) throws RecursoNaoEncontradoException, NegocioException {
        return ResponseEntity.status(HttpStatus.OK).body(tipologiaCursoService.alterar(id, dto));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> remover(@PathVariable("id") Long id) throws RecursoNaoEncontradoException, NegocioException {
        tipologiaCursoService.excluir(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<TipologiaRespDto> obter(@PathVariable("id") Long id) throws RecursoNaoEncontradoException, NegocioException {
        return ResponseEntity.ok(tipologiaCursoService.obter(id));
    }
}
