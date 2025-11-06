package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteReqDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteRespDto;
import br.gov.rj.pcapacitacao.service.PerguntaFrequenteService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/perguntas")
@Data
public class PerguntaFrequenteController {
    @Autowired
    private final PerguntaFrequenteService perguntaFrequenteService;

//    @GetMapping("/paginado")
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PageableRespDto<PerguntaFrequenteRespDto>> pesquisarAvisos(PerguntaFiltroDto filtro) {
        return ResponseEntity.ok(perguntaFrequenteService.pesquisarPerguntas(filtro));
    }

    @GetMapping("/total-perguntas")
    public ResponseEntity<Long> obterTotalAvisos() {
        return ResponseEntity.ok(perguntaFrequenteService.obterTotalPerguntas());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> incluirPergunta(@Valid @RequestBody PerguntaFrequenteReqDto dto) throws NegocioException {

        perguntaFrequenteService.incluirPergunta(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> alterarPergunta(@Valid @RequestBody PerguntaFrequenteReqDto dto) throws NegocioException {
        perguntaFrequenteService.alterarPergunta(dto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> remover(@PathVariable("id") Long id) throws NegocioException {
        perguntaFrequenteService.excluirPergunta(id);
        return new ResponseEntity<Void>(HttpStatus.OK);
    }

    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PerguntaFrequenteRespDto> obterPergunta(@PathVariable("id") Long id) throws NegocioException {
        return ResponseEntity.ok(perguntaFrequenteService.obterPergunta(id));
    }
}
