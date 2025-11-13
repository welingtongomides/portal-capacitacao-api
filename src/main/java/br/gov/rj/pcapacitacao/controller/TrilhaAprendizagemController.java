package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemReqDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemRespDto;
import br.gov.rj.pcapacitacao.service.AvisoService;
import br.gov.rj.pcapacitacao.service.TrilhaAprendizagemService;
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
@RequestMapping("/trilhasaprendizagem")
@Data
public class TrilhaAprendizagemController {
    @Autowired
    private final TrilhaAprendizagemService trilhaService;

    @PostMapping
    public ResponseEntity<TrilhaAprendizagemRespDto> incluir(@Valid @RequestBody TrilhaAprendizagemReqDto dto) throws ApplicationException {
        return ResponseEntity.ok(trilhaService.incluir(dto));
    }

    @PutMapping("{id}")
    public ResponseEntity<TrilhaAprendizagemRespDto> alterar(@PathVariable("id") Long id, @Valid @RequestBody TrilhaAprendizagemReqDto dto) throws ApplicationException {
        return ResponseEntity.ok(trilhaService.alterar(id, dto));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<TrilhaAprendizagemRespDto> obter(@PathVariable("id") Long id) throws ApplicationException {
        return ok(trilhaService.obter(id));
    }

    @GetMapping(path = "/pesquisar")
    public ResponseEntity<PageableRespDto<TrilhaAprendizagemItemRespDto>> pesquisar(@Valid TrilhaAprendizagemFiltroDto filtro) {
        return ok(trilhaService.pesquisar(filtro));
    }

    @GetMapping("/ultima-ordem")
    public ResponseEntity<Long> ultimaOrdem() {
        return ok(trilhaService.ultimaOrdem());
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> remover(@PathVariable("id") Long id) throws ApplicationException {
        trilhaService.excluir(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
