package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AndamentoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AulaCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AvaliacaoAnoItemDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AvaliacaoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.CanceladoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.CancelamentoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.PainelAvaliacaoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ProgressoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.RegistrarAulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.RegistrarAvaliacaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.RegistrarTentativaAvaliacaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ResultadoAvaliacaoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.progresso.ProgressoCurso;
import br.gov.rj.pcapacitacao.service.InscricaoService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("/progresso")
@Data
public class ProgressoController {
    @Autowired
    private final InscricaoService inscricaoService;

    @GetMapping("/{id}/progresso-curso")
    public ResponseEntity<ProgressoCurso> progressoCurso(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(inscricaoService.progressoCurso(id));
    }

    @PostMapping("/{id}/iniciar")
    public ResponseEntity<Boolean> iniciar(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        inscricaoService.iniciarCurso(id);
        return ResponseEntity.ok(Boolean.TRUE);
    }

    @PostMapping("/{id}/registraraula")
    public ResponseEntity<Boolean> registrarAula(@PathVariable("id") Long id,
                                                 @Valid @RequestBody RegistrarAulaReqDto request)
            throws RecursoNaoEncontradoException, NegocioException {
        inscricaoService.registrarAula(id, request);
        return ResponseEntity.ok(Boolean.TRUE);
    }

    @GetMapping("{id}/tentativa-avaliacao")
    public ResponseEntity<ResultadoAvaliacaoRespDto> quantidadeTentativasAvalicao(@PathVariable("id") Long id,
                                                                                  @RequestParam("avaliacaoId") Long avaliacaoId) throws RecursoNaoEncontradoException {
        ResultadoAvaliacaoRespDto resultado = inscricaoService.quantidadeTentativasAvaliacao(id, avaliacaoId);
        return ResponseEntity.ok(resultado);
    }

    @PostMapping("/{id}/registrar-tentativa-avaliacao")
    public ResponseEntity<Boolean> registrarTentativaAvaliacao(@PathVariable("id") Long id,
                                                               @Valid @RequestBody RegistrarTentativaAvaliacaoReqDto request) throws RecursoNaoEncontradoException, NegocioException {
        inscricaoService.registrarTentativaAvaliacao(id, request);
        return ResponseEntity.ok(Boolean.TRUE);
    }

    @PostMapping("/{id}/registrar-avaliacao")
    public ResponseEntity<Boolean> registrarAvaliacao(@PathVariable("id") Long id,
                                                      @Valid @RequestBody RegistrarAvaliacaoReqDto request) throws RecursoNaoEncontradoException, NegocioException {
        inscricaoService.registrarAvaliacao(id, request);
        return ResponseEntity.ok(Boolean.TRUE);
    }

    @GetMapping("{id}/aulas/modulo/{idModulo}")
    public ResponseEntity<List<AulaCursoRespDto>> obterAulas(@PathVariable("id") Long id, @PathVariable("idModulo") Long idModulo) {
        return ResponseEntity.ok(inscricaoService.obterAulas(id, idModulo));
    }

    @GetMapping("{id}/avaliacoes/modulo/{idModulo}")
    public ResponseEntity<List<AvaliacaoCursoRespDto>> obterAvaliacoes(@PathVariable("id") Long id, @PathVariable("idModulo") Long idModulo) {
        return ResponseEntity.ok(inscricaoService.obterAvaliacoes(id, idModulo));
    }

    @GetMapping("/{id}/listar")
    public ResponseEntity<ProgressoCursoRespDto> obterProgressoCurso(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(inscricaoService.obterProgressoCurso(id));
    }

    @GetMapping("/{id}/certificadohabilitado")
    public ResponseEntity<Boolean> obterCertificadoHabilitado(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(inscricaoService.obterCertificadoHabilitado(id));
    }

    @GetMapping("/{id}/cancelamentohabilitado")
    public ResponseEntity<Boolean> obterCancelamentoHabilitado(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(inscricaoService.obterCancelamentoHabilitado(id));
    }

    @GetMapping("/{id}/andamentocorrente")
    public ResponseEntity<AndamentoItemRespDto> obterAndamentoCorrente(@PathVariable("id") Long id) {
        return ResponseEntity.ok(inscricaoService.obterAndamentoCorrente(id));
    }

    @GetMapping("/{id}/cursoabandonado")
    public ResponseEntity<Boolean> obterCursoAbandonado(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(inscricaoService.obterCursoAbandonado(id));
    }

    @GetMapping(path = "/cancelados")
    public ResponseEntity<PageableRespDto<CancelamentoRespDto>> pesquisar(@Valid CanceladoFiltroDto filtro) {
        return ok(inscricaoService.pesquisarCancelado(filtro));
    }

    @GetMapping(path = "/avaliacoesano")
    public ResponseEntity<List<AvaliacaoAnoItemDto>> pesquisarAvaliacoesAno(@Valid PainelAvaliacaoFiltroDto dto) {
        return ok(inscricaoService.pesquisarAvaliacoesAno(dto));
    }
}
