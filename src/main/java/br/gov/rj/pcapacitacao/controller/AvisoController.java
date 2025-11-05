package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.AvisoDto;
import br.gov.rj.pcapacitacao.model.dto.AvisoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.service.AvisoService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;


@RestController
@RequestMapping("/avisos")
@Data
public class AvisoController {
    @Autowired
    private final AvisoService avisoService;

    @GetMapping("/paginado")
    public ResponseEntity<PageableRespDto<AvisoDto>> pesquisarAvisos(AvisoFiltroDto filtro) {
        return ok(avisoService.pesquisarAvisos(filtro));
    }

    @GetMapping("/totalavisos")
    public ResponseEntity<Long> obterTotalAvisos() {
        return ok(avisoService.obterTotalAvisos());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> incluirAviso(
            @RequestBody AvisoDto dto) throws ApplicationException {

        avisoService.incluirAviso(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> alterarAviso(
            @RequestBody AvisoDto dto) throws ApplicationException {
        avisoService.alterarAviso(dto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> remover(@PathVariable("id") Long id) throws ApplicationException {
        avisoService.excluirAviso(id);
        return new ResponseEntity<Void>(HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<AvisoDto> obterAviso(@PathVariable("id") Long id) throws ApplicationException {
        return ok(avisoService.obterAviso(id));
    }
}
