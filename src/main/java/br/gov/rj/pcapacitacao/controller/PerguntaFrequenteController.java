package br.gov.rj.pcapacitacao.controller;

import static org.springframework.http.ResponseEntity.ok;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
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
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteReqDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteRespDto;
import br.gov.rj.pcapacitacao.service.PerguntaFrequenteService;
import jakarta.validation.Valid;
import lombok.Data;


@RestController
@RequestMapping("/perguntas")
@Data
public class PerguntaFrequenteController {
    @Autowired
    private final PerguntaFrequenteService perguntaFrequenteService;

    @GetMapping("pesquisa")
    @Secured("role_perguntas_frequentes_consultar")
    public ResponseEntity<PageableRespDto<PerguntaFrequenteRespDto>> pesquisar(PerguntaFiltroDto filtro) {
        return ResponseEntity.ok(perguntaFrequenteService.pesquisar(filtro));
    }

    @GetMapping(path = "/listar")
    @Secured("role_perguntas_frequentes_consultar")
    public ResponseEntity<List<PerguntaFrequenteItemRespDto>> listar() {
        return ok(perguntaFrequenteService.listar());
    }

    @GetMapping("/ultima-ordem")
    @Secured({"role_perguntas_frequentes_incluir", "role_perguntas_frequentes_alterar"})
    public ResponseEntity<Long> ultimaOrdem() {
        return ResponseEntity.ok(perguntaFrequenteService.ultimaOrdem());
    }

    @PostMapping
    @Secured("role_perguntas_frequentes_incluir")
    public ResponseEntity<PerguntaFrequenteRespDto> incluir( @Valid @RequestBody PerguntaFrequenteReqDto dto) throws NegocioException {
        return ResponseEntity.status(HttpStatus.OK).body(perguntaFrequenteService.incluir(dto));
    }

    @PutMapping(value = "/{id}")
    @Secured("role_perguntas_frequentes_alterar")
    public ResponseEntity<PerguntaFrequenteRespDto> alterar(@PathVariable("id") Long id, @Valid @RequestBody PerguntaFrequenteReqDto dto) throws RecursoNaoEncontradoException, NegocioException {
        return ResponseEntity.status(HttpStatus.OK).body(perguntaFrequenteService.alterar(id, dto));
    }

    @DeleteMapping(path = "/{id}")
    @Secured("role_perguntas_frequentes_excluir")
    public ResponseEntity<Void> remover(@PathVariable("id") Long id) throws RecursoNaoEncontradoException, NegocioException {
        perguntaFrequenteService.excluir(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<PerguntaFrequenteRespDto> obterPergunta(@PathVariable("id") Long id) throws RecursoNaoEncontradoException, NegocioException {
        return ResponseEntity.ok(perguntaFrequenteService.obter(id));
    }
}
