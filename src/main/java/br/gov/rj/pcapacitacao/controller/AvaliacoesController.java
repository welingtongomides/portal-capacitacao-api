package br.gov.rj.pcapacitacao.controller;

import static org.springframework.http.ResponseEntity.ok;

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
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvaliacaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvaliacaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvalicaoesFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.QuestaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.QuestaoSemRespostaRespDto;
import br.gov.rj.pcapacitacao.service.AvaliacaoService;
import jakarta.validation.Valid;
import lombok.Data;


@RestController
@RequestMapping("/avaliacoes")
@Data
public class AvaliacoesController {

    @Autowired
    private final AvaliacaoService service;

    @PostMapping
    public ResponseEntity<AvaliacaoRespDto<QuestaoRespDto>> incluir(@Valid @RequestBody AvaliacaoReqDto dto) throws ApplicationException {
        return ok(service.incluir(dto));
    }

    @GetMapping("/modulo/{idModulo}")
    public ResponseEntity<PageableRespDto<AvaliacaoRespDto<QuestaoRespDto>>> obterAvaliacoesModulo(@PathVariable("idModulo") Long idModulo,
                                                                                   AvalicaoesFiltroDto filtro) throws RecursoNaoEncontradoException {
        return ok(service.obterAvaliacoesModulo(idModulo, filtro));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<AvaliacaoRespDto<QuestaoRespDto>> obter(@PathVariable("id") Long id) throws ApplicationException {
        return ok(service.obter(id));
    }

    @GetMapping(path = "/{id}/publico")
    public ResponseEntity<AvaliacaoRespDto<QuestaoSemRespostaRespDto>> obterAvaliacoesSemResposta(@PathVariable("id") Long id) throws ApplicationException {
        return ok(service.obterAvaliacoesSemResposta(id));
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
