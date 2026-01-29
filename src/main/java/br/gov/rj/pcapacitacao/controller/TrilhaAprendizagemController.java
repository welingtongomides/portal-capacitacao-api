package br.gov.rj.pcapacitacao.controller;

import static org.springframework.http.ResponseEntity.ok;

import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemDto;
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

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemReqDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemRespDto;
import br.gov.rj.pcapacitacao.service.TrilhaAprendizagemService;
import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;


@RestController
@RequestMapping("/trilhas")
@Data
public class TrilhaAprendizagemController {
    @Autowired
    private final TrilhaAprendizagemService trilhaService;

    @PostMapping
    @Secured("role_trilhas_de_aprendizagem_incluir")
    public ResponseEntity<TrilhaAprendizagemRespDto> incluir(@Valid @RequestBody TrilhaAprendizagemReqDto dto) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(trilhaService.incluir(dto));
    }

    @PutMapping("{id}")
    @Secured("role_trilhas_de_aprendizagem_alterar")
    public ResponseEntity<TrilhaAprendizagemRespDto> alterar(@PathVariable("id") Long id, @Valid @RequestBody TrilhaAprendizagemReqDto dto) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(trilhaService.alterar(id, dto));
    }

    @GetMapping(path = "/pesquisar")
    @Secured("role_trilhas_de_aprendizagem_consultar")
    public ResponseEntity<PageableRespDto<TrilhaAprendizagemItemRespDto>> pesquisar(@Valid TrilhaAprendizagemFiltroDto filtro) {
        return ok(trilhaService.pesquisar(filtro));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<TrilhaAprendizagemRespDto> obter(@PathVariable("id") Long id) throws ApplicationException {
        return ok(trilhaService.obter(id));
    }

    @GetMapping("/ultima-ordem")
    @Secured({"role_trilhas_de_aprendizagem_incluir", "role_trilhas_de_aprendizagem_alterar"})
    public ResponseEntity<Long> ultimaOrdem() {
        return ok(trilhaService.ultimaOrdem());
    }

    @DeleteMapping(path = "/{id}")
    @Secured("role_trilhas_de_aprendizagem_excluir")
    public ResponseEntity<Void> remover(@PathVariable("id") Long id) throws ApplicationException {
        trilhaService.excluir(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping(path = "/listar")
    @Secured("role_trilhas_de_aprendizagem_consultar")
    public ResponseEntity<List<TrilhaAprendizagemDto>> listarTrilhaAprendizagem() {
        return ok(trilhaService.listarTrilhas());
    }
}
