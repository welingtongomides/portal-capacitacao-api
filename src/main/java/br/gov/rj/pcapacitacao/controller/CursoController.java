package br.gov.rj.pcapacitacao.controller;

import java.util.List;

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
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.comentario.ComentarioReqDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoItemTrilhaRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoReqDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoTipologiaRespDto;
import br.gov.rj.pcapacitacao.service.CursoService;
import jakarta.validation.Valid;
import lombok.Data;


@RestController
@RequestMapping("/cursos")
@Data
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @GetMapping(path = "/tipologia/{id}")
    public ResponseEntity<List<CursoTipologiaRespDto>> obterCursoPorTipologia(@PathVariable("id") Long id) throws ApplicationException {
        return ResponseEntity.ok(cursoService.obterCursoPorTipologia(id));
    }

    @GetMapping(path = "/trilha/{id}")
    public ResponseEntity<List<CursoItemTrilhaRespDto>> obterCursoPorTrilha(@PathVariable("id") Long id) throws ApplicationException {
        return ResponseEntity.ok(cursoService.obterCursoPorTrilha(id));
    }

    @GetMapping(path = "/meus-cursos/{id}")
    public ResponseEntity<List<CursoItemRespDto>> obterMeusCursos(@PathVariable Long id) throws ApplicationException {
        return ResponseEntity.ok(cursoService.obterMeusCursosCertificado(id));
    }

    @Secured("role_cursos_avaliar_curso")
    @PostMapping(path = "/avaliacao")
    public ResponseEntity<Boolean> gravarAvaliacao(@Valid @RequestBody ComentarioReqDto dto) throws RecursoNaoEncontradoException {
        cursoService.gravarAvaliacao(dto);
        return ResponseEntity.ok(Boolean.TRUE);
    }

    @Secured("role_cursos_incluir")
    @PostMapping
    public ResponseEntity<CursoRespDto> incluir(@Valid @RequestBody CursoReqDto request) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.incluir(request));
    }

    @Secured("role_cursos_alterar")
    @PutMapping("/{id}")
    public ResponseEntity<CursoRespDto> alterar(@PathVariable("id") Long id,
                                                @Valid @RequestBody CursoReqDto request) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(cursoService.alterar(id, request));
    }

    @Secured("role_cursos_excluir")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) throws RecursoNaoEncontradoException, NegocioException {
        cursoService.deletar(id);
        return ResponseEntity.ok().build();
    }

    @Secured({"role_cursos_consultar", "role_cursos_visualizar", "role_cursos_visualizar_detalhes_do_curso"})
    @GetMapping("/{id}")
    public ResponseEntity<CursoRespDto> obter(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(cursoService.obter(id));
    }

    @Secured("role_cursos_consultar")
    @GetMapping(path = "/listar")
    public ResponseEntity<List<CursoItemRespDto>> listar() {
        return ResponseEntity.ok(cursoService.listar());
    }

    @Secured("role_cursos_consultar")
    @GetMapping(path = "/paginado")
    public ResponseEntity<PageableRespDto<CursoRespDto>> pesquisar(CursoFiltroDto filtro) {
        return ResponseEntity.ok(cursoService.pesquisar(filtro));
    }

    @GetMapping(path = "/instrutor/{id}/vinculo")
    public ResponseEntity<Boolean> isInstrutorVinculado(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(cursoService.isInstrutorVinculado(id));
    }
}
