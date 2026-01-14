package br.gov.rj.pcapacitacao.controller;

import static org.springframework.http.ResponseEntity.ok;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.catalogocurso.ContadoresDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoCatalogoDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoCatalogoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemDto;
import br.gov.rj.pcapacitacao.service.CatalogoCursoService;
import br.gov.rj.pcapacitacao.service.CursoService;
import lombok.Data;

@RestController
@RequestMapping("/catalogo-curso")
@Data
public class CatalogoCursoController {
	
	private final CatalogoCursoService catalogoCursoService;
	private final CursoService cursoService;
	
	@GetMapping(path = "/contadores")
    public ResponseEntity<ContadoresDto> listar() {
        return ok(catalogoCursoService.obterContadores());
    }
	
	@GetMapping(path = "/lista-carga-horaria")
    public ResponseEntity<List<Integer>> listarCargaHoraria() {
        return ok(catalogoCursoService.listaCargaHoraria());
    }
	
	@GetMapping(path = "/lista-trilha-aprendizagem")
    public ResponseEntity<List<TrilhaAprendizagemDto>> listarTrilhaAprendizagem() {
        return ok(catalogoCursoService.listaTrilhaAprendizagem());
    }
	
	@GetMapping(path = "/paginado")
    public ResponseEntity<PageableRespDto<CursoCatalogoDto>> pesquisar(CursoCatalogoFiltroDto filtro) {
        return ResponseEntity.ok(catalogoCursoService.pesquisar(filtro));
    }
	
	@GetMapping("/detalhamento/{idCurso}")
    public ResponseEntity<CursoRespDto> obter(@PathVariable("idCurso") Long idCurso) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(cursoService.obter(idCurso));
    }

}
