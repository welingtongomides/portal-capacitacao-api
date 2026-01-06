package br.gov.rj.pcapacitacao.controller.pub;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoItemTrilhaRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoRespDto;
import br.gov.rj.pcapacitacao.service.CursoService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/pub/cursos")
@Data
public class CursoPublicoController {
    @Autowired
    private CursoService cursoService;

    @GetMapping(path = "/pesquisar")
    public ResponseEntity<PageableRespDto<CursoRespDto>> pesquisar(@Valid CursoFiltroDto filtro) {
        return ResponseEntity.ok(cursoService.pesquisar(filtro));
    }

    @GetMapping(path = "/trilha/{id}")
    public ResponseEntity<List<CursoItemTrilhaRespDto>> obterCursoPorTrilha(@PathVariable("id") Long id) throws ApplicationException {
        return ResponseEntity.ok(cursoService.obterCursoPorTrilha(id));
    }
}
