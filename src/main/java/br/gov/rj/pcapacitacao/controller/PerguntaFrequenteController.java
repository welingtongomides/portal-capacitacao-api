package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteReqDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteRespDto;
import br.gov.rj.pcapacitacao.service.PerguntaFrequenteService;
import jakarta.validation.Valid;
import lombok.Data;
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

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;


@RestController
@RequestMapping("/perguntas")
@Data
public class PerguntaFrequenteController {
    @Autowired
    private final PerguntaFrequenteService perguntaFrequenteService;

    @GetMapping("pesquisa")
    public ResponseEntity<PageableRespDto<PerguntaFrequenteRespDto>> pesquisar(PerguntaFiltroDto filtro) {
        return ResponseEntity.ok(perguntaFrequenteService.pesquisar(filtro));
    }

    @GetMapping(path = "/listar")
    public ResponseEntity<List<PerguntaFrequenteItemRespDto>> listar() {
        return ok(perguntaFrequenteService.listar());
    }

    @GetMapping("/ultima-ordem")
    public ResponseEntity<Long> ultimaOrdem() {
        return ResponseEntity.ok(perguntaFrequenteService.ultimaOrdem());
    }

    @PostMapping("{id}")
    public ResponseEntity<Void> incluir( @Valid @RequestBody PerguntaFrequenteReqDto dto) throws NegocioException {
        perguntaFrequenteService.incluir(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Void> alterar(@PathVariable("id") Long id, @Valid @RequestBody PerguntaFrequenteReqDto dto) throws NegocioException {
        perguntaFrequenteService.alterar(id, dto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> remover(@PathVariable("id") Long id) throws NegocioException {
        perguntaFrequenteService.excluir(id);
        return new ResponseEntity<Void>(HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<PerguntaFrequenteRespDto> obterPergunta(@PathVariable("id") Long id) throws NegocioException {
        return ResponseEntity.ok(perguntaFrequenteService.obter(id));
    }
}
