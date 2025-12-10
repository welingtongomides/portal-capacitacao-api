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

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoRespDto;
import br.gov.rj.pcapacitacao.service.AvisoService;
import jakarta.validation.Valid;
import lombok.Data;


@RestController
@RequestMapping("/avisos")
@Data
public class AvisoController {
    @Autowired
    private final AvisoService avisoService;

    @PostMapping
    public ResponseEntity<AvisoRespDto> incluir(@Valid @RequestBody AvisoReqDto dto) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(avisoService.incluir(dto));
    }

    @PutMapping("{id}")
    public ResponseEntity<AvisoRespDto> alterar(@PathVariable("id") Long id, @Valid @RequestBody AvisoReqDto dto) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(avisoService.alterar(id, dto));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<AvisoRespDto> obter(@PathVariable("id") Long id) throws ApplicationException {
        return ok(avisoService.obter(id));
    }

    @GetMapping(path = "/pesquisar")
    public ResponseEntity<PageableRespDto<AvisoItemRespDto>> pesquisar(@Valid AvisoFiltroDto filtro) {
        return ok(avisoService.pesquisar(filtro));
    }

    @GetMapping(path = "/listar")
    public ResponseEntity<List<AvisoItemListRespDto>> listar() {
        return ok(avisoService.listar());
    }

    @GetMapping("/ultima-ordem")
    public ResponseEntity<Long> ultimaOrdem() {
        return ok(avisoService.ultimaOrdem());
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> remover(@PathVariable("id") Long id) throws ApplicationException {
        avisoService.excluir(id);
        return ResponseEntity.ok().build();
    }
}
