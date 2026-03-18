package br.gov.rj.pcapacitacao.controller;

import static org.springframework.http.ResponseEntity.ok;

import java.util.List;

import br.gov.rj.pcapacitacao.model.dto.painel.InscritosRespDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.comentario.ComentarioFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.comentario.ComentarioRespDto;
import br.gov.rj.pcapacitacao.model.dto.comentario.ResumoComentarioRespDto;
import br.gov.rj.pcapacitacao.model.dto.comentario.TotalComentarioRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AvaliacaoAnoItemDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.CancelamentoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.PainelAvaliacaoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.AlunoInscricaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.painel.PainelAdmDto;
import br.gov.rj.pcapacitacao.model.dto.painel.PainelFiltroDto;
import br.gov.rj.pcapacitacao.service.ComentarioService;
import br.gov.rj.pcapacitacao.service.InscricaoService;
import br.gov.rj.pcapacitacao.service.PainelService;
import jakarta.validation.Valid;
import lombok.Data;

@Secured("role_painel_admin_consultar")
@RestController
@RequestMapping("/painel")
@Data
public class PainelController {
    @Autowired
    PainelService painelService;
    @Autowired
    InscricaoService inscricaoService;
    @Autowired
    ComentarioService comentarioService;

    @GetMapping("/admin/inscricoes")
    public ResponseEntity<PainelAdmDto> obterInscricoesPainel(PainelFiltroDto filtro) {
        return ResponseEntity.ok(painelService.obterInscricoesPainel(filtro));
    }

    @GetMapping(path = "/admin/cancelados")
    @Secured("role_painel_admin_consultar_cancelados")
    public ResponseEntity<PageableRespDto<CancelamentoRespDto>> pesquisarCancelados(@Valid PainelFiltroDto filtro) {
        return ok(inscricaoService.pesquisarCancelado(filtro));
    }

    @GetMapping(path = "/admin/alunosinscritos")
    @Secured("role_painel_admin_consultar_inscritos")
    public ResponseEntity<PageableRespDto<AlunoInscricaoRespDto>> pesquisarAlunosInscritos(@Valid PainelFiltroDto filtro) {
        return ok(inscricaoService.pesquisarAlunosInscritos(filtro));
    }

    @GetMapping(path = "/admin/alunoscursoabandonado")
    @Secured("role_painel_admin_consultar_abandonados")
    public ResponseEntity<PageableRespDto<AlunoInscricaoRespDto>> pesquisarAlunosCursoAbandonado(@Valid PainelFiltroDto filtro) {
        return ok(inscricaoService.pesquisarAlunosCursoAbandonado(filtro));
    }

    @GetMapping(path = "/admin/alunoscursoconcluido")
    @Secured("role_painel_admin_consultar_concluidos")
    public ResponseEntity<PageableRespDto<AlunoInscricaoRespDto>> pesquisarAlunosCursoConcluido(@Valid PainelFiltroDto filtro) {
        return ok(inscricaoService.pesquisarAlunosCursoConcluido(filtro));
    }

    @GetMapping(path = "/admin/canceladoslist")
    public ResponseEntity<List<CancelamentoRespDto>> pesquisarCanceladosList(@Valid PainelFiltroDto filtro) throws ApplicationException {
        return ok(inscricaoService.pesquisarCanceladoList(filtro));
    }

    @GetMapping(path = "/admin/comentarios")
    @Secured("role_painel_admin_consultar_comentarios")
    public ResponseEntity<PageableRespDto<ComentarioRespDto>> pesquisarComentarios(ComentarioFiltroDto filtro) {
        return ok(comentarioService.pesquisar(filtro));
    }

    @GetMapping(path = "/admin/comentarios/instrutor")
    public ResponseEntity<PageableRespDto<ComentarioRespDto>> pesquisarComentariosInstrutor(ComentarioFiltroDto filtro) {
        return ok(comentarioService.pesquisarComentariosInstrutor(filtro));
    }

    @GetMapping(path = "/admin/totalcomentarios")
    public ResponseEntity<TotalComentarioRespDto> pesquisarTotalComentarios() {
        return ok(comentarioService.pesquisarTotalComentarios());
    }

    @GetMapping(path = "/admin/totalcomentarios/instrutor/{id}")
    public ResponseEntity<TotalComentarioRespDto> pesquisarTotalComentariosInstrutor(@PathVariable("id") Long id) throws ApplicationException {
        return ok(comentarioService.pesquisarTotalComentariosInstrutor(id));
    }

    @GetMapping(path = "/admin/sumariocomentarios")
    @Secured("role_painel_admin_consultar_comentarios")
    public ResponseEntity<ResumoComentarioRespDto> pesquisarResumoComentarios() {
        return ok(comentarioService.pesquisarResumoComentario());
    }

    @GetMapping(path = "/admin/resumocomentarios/{id}")
    @Secured("role_painel_admin_consultar_comentarios")
    public ResponseEntity<ResumoComentarioRespDto> pesquisarResumoComentarios(@PathVariable("id") Long id) {
        return ok(comentarioService.pesquisarResumoComentario(id));
    }

    @GetMapping(path = "/admin/avaliacoesano")
    public ResponseEntity<List<AvaliacaoAnoItemDto>> pesquisarAvaliacoesAno(@Valid PainelAvaliacaoFiltroDto dto) {
        return ok(painelService.pesquisarAvaliacoesAno(dto));
    }

    @GetMapping(path = "/feedback/{id}")
    @Secured("role_painel_admin_consultar_comentarios")
    public ResponseEntity<ComentarioRespDto> obter(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(comentarioService.obter(id, false));
    }

    @GetMapping(path = "/feedbackanonimo/{id}")
    @Secured("role_painel_admin_consultar_comentarios")
    public ResponseEntity<ComentarioRespDto> obterAnonimo(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(comentarioService.obter(id, true));
    }

    @GetMapping(path = "/anoprimeirainscricao")
    public ResponseEntity<Integer> obterMenorDataInscricao() {
        return ResponseEntity.ok(painelService.obterMenorDataInscricao());
    }

    @GetMapping(path = "/dadospainel")
    public ResponseEntity<List<InscritosRespDto>> obterDadosPainel() {
        return ResponseEntity.ok(painelService.obterDadosPainel());
    }
 }
