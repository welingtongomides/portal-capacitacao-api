package br.gov.rj.pcapacitacao.controller;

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
@RequestMapping("/avisos")
@Data
public class AvisoController {
    @Autowired
    private final AvisoService avisoService;

    @PostMapping
    public ResponseEntity<Void> incluir(
            @Valid @RequestBody AvisoReqDto dto) throws ApplicationException {

        avisoService.incluir(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> alterar(@PathVariable("id") Long id,
            @Valid @RequestBody AvisoReqDto dto) throws ApplicationException {
        avisoService.alterar(id, dto);
        return ResponseEntity.status(HttpStatus.OK).build();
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
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
