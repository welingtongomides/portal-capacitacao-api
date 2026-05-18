package br.gov.rj.pcapacitacao.controller;

import java.util.List;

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
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaListaDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.paginaaula.PaginaAulaRespDto;
import br.gov.rj.pcapacitacao.service.PaginaAulaService;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequestMapping("/paginas-aula")
@RequiredArgsConstructor
@Data
@RestController
public class PaginaAulaController {

    private final PaginaAulaService service;

    @Secured("role_cursos_aula_pagina_consultar")
    @GetMapping(path = "/paginado")
    public ResponseEntity<PageableRespDto<PaginaAulaDto>> pesquisar(@Valid PaginaAulaFiltroDto filtro) {
        return ResponseEntity.ok(service.pesquisar(filtro));
    }

    @Secured({"role_cursos_aula_pagina_consultar", "role_cursos_aula_pagina_visualizar"})
    @GetMapping(path = "/aula/{idAula}")
    public ResponseEntity<List<PaginaAulaRespDto>> listarPorAula(@PathVariable("idAula") Long idAula) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.listarPorAula(idAula));
    }

    /**
     * Lista resumida (campos mínimos) das páginas de uma aula, via query nativa.
     * Usada pela grid na tela de edição da aula.
     */
    @Secured({"role_cursos_aula_pagina_consultar", "role_cursos_aula_pagina_visualizar"})
    @GetMapping(path = "/aula/{idAula}/resumo")
    public ResponseEntity<List<PaginaAulaListaDto>> listarResumoPorAula(@PathVariable("idAula") Long idAula)
            throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.listarResumoPorAula(idAula));
    }

    /**
     * Lista páginas publicadas de uma aula (com blocos publicados).
     * Usado pela tela do aluno no fluxo de progresso — sem role administrativa,
     * basta o usuário estar autenticado.
     */
    @GetMapping(path = "/aula/{idAula}/publicadas")
    public ResponseEntity<List<PaginaAulaRespDto>> listarPublicadasPorAula(@PathVariable("idAula") Long idAula) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.listarPublicadasPorAula(idAula));
    }

    @Secured("role_cursos_aula_pagina_visualizar")
    @GetMapping("/{id}")
    public ResponseEntity<PaginaAulaRespDto> obter(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obter(id));
    }

    @Secured("role_cursos_aula_pagina_excluir")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        service.deletar(id);
        return ResponseEntity.ok().build();
    }

    @Secured("role_cursos_aula_pagina_incluir")
    @PostMapping
    public ResponseEntity<PaginaAulaRespDto> salvar(@RequestBody @Valid PaginaAulaReqDto reqDto) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(reqDto));
    }

    @Secured("role_cursos_aula_pagina_alterar")
    @PutMapping("/{id}")
    public ResponseEntity<PaginaAulaRespDto> atualizar(@PathVariable("id") Long id,
                                                       @RequestBody @Valid PaginaAulaReqDto reqDto) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(service.alterar(id, reqDto));
    }

    @GetMapping("/ultima-ordem/aula/{idAula}")
    @Secured({"role_cursos_aula_pagina_incluir", "role_cursos_aula_pagina_alterar"})
    public ResponseEntity<Long> ultimaOrdemPorAula(@PathVariable("idAula") Long idAula) {
        return ResponseEntity.ok(service.ultimaOrdemPorAula(idAula));
    }

    @GetMapping("/ultima-ordem-bloco/{idPagina}")
    @Secured({"role_cursos_aula_pagina_incluir", "role_cursos_aula_pagina_alterar"})
    public ResponseEntity<Long> ultimaOrdemBloco(@PathVariable("idPagina") Long idPagina) {
        return ResponseEntity.ok(service.ultimaOrdemBloco(idPagina));
    }
}
