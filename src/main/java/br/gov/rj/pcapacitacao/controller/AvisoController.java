package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.service.AvisoService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.ResponseEntity.ok;


@RestController
@RequestMapping("/avisos")
@Data
public class AvisoController {
    @Autowired
    private final AvisoService avisoService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> incluirAviso(
            @RequestBody AvisoReqDto dto) throws ApplicationException {

        avisoService.incluirAviso(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> alterarAviso(
            @RequestBody AvisoReqDto dto) throws ApplicationException {
        avisoService.alterarAviso(dto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AvisoRespDto> obterAviso(@PathVariable("id") Long id) throws ApplicationException {
        return ok(avisoService.obterAviso(id));
    }

    @GetMapping(path = "/paginado", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PageableRespDto<AvisoItemRespDto>> pesquisarAvisos(AvisoFiltroDto filtro) {
        return ok(avisoService.pesquisarAvisos(filtro));
    }

    @GetMapping("/total-avisos")
    public ResponseEntity<Long> obterTotalAvisos() {
        return ok(avisoService.obterTotalAvisos());
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> remover(@PathVariable("id") Long id) throws ApplicationException {
        avisoService.excluirAviso(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
