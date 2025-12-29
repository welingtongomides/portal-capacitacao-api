package br.gov.rj.pcapacitacao.controller;

import static org.springframework.http.ResponseEntity.ok;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.catalogocurso.ContadoresDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoCatalogoDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoCatalogoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemDto;
import br.gov.rj.pcapacitacao.service.CatalogoCursoService;
import lombok.Data;

@RestController
@RequestMapping("/catalogo-curso")
@Data
public class CatalogoCursoController {
	
	private final CatalogoCursoService catalogoCursoService;
	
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

}
