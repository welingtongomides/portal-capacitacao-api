package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoRespDto;
import br.gov.rj.pcapacitacao.service.CursoService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pub/cursos")
@Data
public class CursoPublicoController {
    @Autowired
    private CursoService cursoService;

    @GetMapping(path = "/pesquisar")
    public ResponseEntity<PageableRespDto<CursoRespDto>> pesquisar(@Valid CursoFiltroDto filtro) {
        return ResponseEntity.ok(cursoService.pesquisar(filtro.getPageNumber(), filtro.getPageSize(),
                filtro.getTitulo(), filtro.getStatus(), filtro.getModalidade(), filtro.getPublicado()));
    }
}
