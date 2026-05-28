package br.gov.rj.pcapacitacao.controller;

import java.util.List;

import br.gov.rj.pcapacitacao.service.ProgressoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AndamentoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AulaCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AvaliacaoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ProgressoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.RegistrarAulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.RegistrarAvaliacaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.RegistrarAvaliacaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ResultadoAvaliacaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.ProgressoCurso;
import br.gov.rj.pcapacitacao.service.InscricaoService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/progresso")
@Data
public class ProgressoController {
    private final InscricaoService inscricaoService;
    private final ProgressoService progressoService;

    @GetMapping("/{id}/progresso-curso")
    public ResponseEntity<ProgressoCurso> progressoCurso(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(progressoService.progressoCurso(id));
    }

    @PostMapping("/{id}/iniciar")
    public ResponseEntity<Boolean> iniciar(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        progressoService.iniciarCurso(id);
        return ResponseEntity.ok(Boolean.TRUE);
    }

    @PostMapping("/{id}/registraraula")
    public ResponseEntity<Boolean> registrarAula(@PathVariable("id") Long id,
                                                 @Valid @RequestBody RegistrarAulaReqDto request)
            throws RecursoNaoEncontradoException, NegocioException {
        progressoService.registrarAula(id, request);
        return ResponseEntity.ok(Boolean.TRUE);
    }

    @GetMapping("{id}/tentativa-avaliacao")
    public ResponseEntity<ResultadoAvaliacaoRespDto> quantidadeTentativasAvalicao(@PathVariable("id") Long id,
                                                                                  @RequestParam("avaliacaoId") Long avaliacaoId) throws RecursoNaoEncontradoException {
        ResultadoAvaliacaoRespDto resultado = progressoService.quantidadeTentativasAvaliacao(id, avaliacaoId);
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("{id}/tentativasrestantes")
    public ResponseEntity<Long> quantidadeTentativasAvalicao(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        Long resultado = progressoService.quantidadeTentativasRestantes(id);
        return ResponseEntity.ok(resultado);
    }

    @PostMapping("/{id}/registrar-avaliacao")
    public ResponseEntity<RegistrarAvaliacaoRespDto> registrarAvaliacao(@PathVariable("id") Long id,
                                                                        @Valid @RequestBody RegistrarAvaliacaoReqDto request) throws RecursoNaoEncontradoException, NegocioException {
        return ResponseEntity.ok(progressoService.registrarAvaliacao(id, request));
    }

    @GetMapping("{id}/aulas/modulo/{idModulo}")
    public ResponseEntity<List<AulaCursoRespDto>> obterAulas(@PathVariable("id") Long id, @PathVariable("idModulo") Long idModulo) {
        return ResponseEntity.ok(progressoService.obterAulas(id, idModulo));
    }

    @GetMapping("{id}/avaliacoes/modulo/{idModulo}")
    public ResponseEntity<List<AvaliacaoCursoRespDto>> obterAvaliacoes(@PathVariable("id") Long id, @PathVariable("idModulo") Long idModulo) {
        return ResponseEntity.ok(progressoService.obterAvaliacoes(id, idModulo));
    }

    @GetMapping("/{id}/listar")
    public ResponseEntity<ProgressoCursoRespDto> obterProgressoCurso(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(progressoService.obterProgressoCurso(id));
    }

    @GetMapping("/{id}/certificadohabilitado")
    public ResponseEntity<Boolean> obterCertificadoHabilitado(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(progressoService.obterCertificadoHabilitado(id));
    }

    @GetMapping("/{id}/cancelamentohabilitado")
    public ResponseEntity<Boolean> obterCancelamentoHabilitado(@PathVariable("id") Long id) throws RecursoNaoEncontradoException, NegocioException {
        return ResponseEntity.ok(inscricaoService.podeCancelarInscricao(id));
    }

    @GetMapping("/{id}/avaliacaohabilitado")
    public ResponseEntity<Boolean> obterAvaliacaoHabilitado(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(progressoService.obterAvaliacaoHabilitado(id));
    }

    @GetMapping("/{id}/andamentocorrente")
    public ResponseEntity<AndamentoItemRespDto> obterAndamentoCorrente(@PathVariable("id") Long id) {
        return ResponseEntity.ok(progressoService.obterAndamentoCorrente(id));
    }

    @GetMapping("/{id}/cursoabandonado")
    public ResponseEntity<Boolean> obterCursoAbandonado(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(progressoService.obterCursoAbandonado(id));
    }
}
