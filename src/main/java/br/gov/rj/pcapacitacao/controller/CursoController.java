package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.CursoReqDto;
import br.gov.rj.pcapacitacao.model.dto.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosDto;
import br.gov.rj.pcapacitacao.service.CursoService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/cursos")
@Data
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @GetMapping(path = "/tipologia/{id}")
    public ResponseEntity<List<CursoRespDto>> obter(@PathVariable("id") Long id) throws ApplicationException {
        return ResponseEntity.ok(cursoService.obterCursoPorTipologia(id));
    }

    @GetMapping(path = "/paginado")
    public ResponseEntity<PageableRespDto<CursoRespDto>> pesquisar(
            @RequestParam(name = "pageNumber", defaultValue = "1") Integer pageNumber,
            @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(name = "titulo", required = false) String titulo,
            @RequestParam(name = "status", required = false) Integer status,
            @RequestParam(name = "modalidade", required = false) Integer modalidade,
            @RequestParam(name = "publicado", required = false) Boolean publicado
    ) {
        return ResponseEntity.ok(cursoService.pesquisar(pageNumber, pageSize, titulo, status,modalidade, publicado));
    }

    @PostMapping
    public ResponseEntity<CursoRespDto> incluir(@Valid @RequestBody CursoReqDto request) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.incluir(request));
    }

    @PutMapping
    public ResponseEntity<CursoRespDto> alterar(@Valid @RequestBody CursoReqDto request) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(cursoService.alterar(request));
    }
}
