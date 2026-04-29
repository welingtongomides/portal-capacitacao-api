package br.gov.rj.pcapacitacao.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AnaliseInscricaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.CancelamentoInscricaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ContaTurmaReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricoesReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.TurmaContasReqDto;
import br.gov.rj.pcapacitacao.service.InscricaoService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/inscricoes")
@Data
public class InscricaoController {
    @Autowired
    private InscricaoService inscricaoService;

    @PostMapping
    public ResponseEntity<InscricaoCursoRespDto> incluir(@Valid @RequestBody ContaTurmaReqDto dto) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(inscricaoService.incluir(dto.getIdConta(), dto.getIdTurma(), null));
    }

    @PostMapping("/lote")
    public ResponseEntity<Void> incluirLote(@Valid @RequestBody TurmaContasReqDto dto) throws RecursoNaoEncontradoException, NegocioException, ApplicationException {
        inscricaoService.incluirLote(dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/cancelar")
    @Secured("role_cursos_cancelar_inscricao_em_cursos")
    public ResponseEntity<Void> cancelar(@PathVariable("id") Long id, @Valid @RequestBody CancelamentoInscricaoReqDto cancelamento) throws ApplicationException {
        inscricaoService.cancelar(id, cancelamento);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/cancelaradm")
    @Secured("role_cursos_cancelar_inscricao_em_cursos")
    public ResponseEntity<Void> cancelarPeloAdm(@PathVariable("id") Long id) throws ApplicationException {
        inscricaoService.cancelarPeloAdm(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/aprovar")
    @Secured("role_cursos_inscricao_aprovar")
    public ResponseEntity<Void> aprovar(@Valid @RequestBody AnaliseInscricaoReqDto dto) throws NegocioException, RecursoNaoEncontradoException {
        inscricaoService.aprovarInscricao(dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/reprovar")
    @Secured("role_cursos_inscricao_reaprovar")
    public ResponseEntity<Void> reprovar(@Valid @RequestBody AnaliseInscricaoReqDto dto) throws NegocioException, RecursoNaoEncontradoException, ApplicationException {
        inscricaoService.reprovarInscricao(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping(path = "/pesquisar")
    @Secured({"role_cursos_gerenciar_inscricoes_dos_alunos", "role_cursos_inscricoes_realizadas_consultar"})
    public ResponseEntity<PageableRespDto<InscricaoItemListRespDto>> pesquisar(@Valid InscricaoFiltroDto filtro) throws ApplicationException {
        return ResponseEntity.ok(inscricaoService.pesquisar(filtro));
    }

    @Secured({"role_cursos_inscricao_visualizar"})
    @GetMapping("{id}")
    public ResponseEntity<InscricaoCursoRespDto> obter(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(inscricaoService.obter(id));
    }
    
    @PostMapping("/inscricoesexistentes")
    public ResponseEntity<List<ContaTurmaReqDto>> obterInscricaoExistente(@Valid @RequestBody InscricoesReqDto contas) {
        return ResponseEntity.ok(inscricaoService.obterInscricoesExistentes(contas));
    }

    @GetMapping("/ativas/{id}/{idTurma}")
    public ResponseEntity<List<ContaTurmaReqDto>> obterInscricoesByContaTurma(@PathVariable("id") Long id, @PathVariable("idTurma") Long idTurma) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(inscricaoService.obterInscricoesByContaTurma(id, idTurma));
    }
    
    @GetMapping("/temsuspencao/{idConta}/{idCurso}")
    public ResponseEntity<Boolean> validar(@PathVariable("idConta") Long idConta, @PathVariable("idCurso") Long idCurso) throws NegocioException {
        return ResponseEntity.ok(inscricaoService.temCursoSuspensoPorAbandono(idConta, idCurso) );
    }

    @GetMapping("/podecancelar/{idInscricaoConta}")
    public ResponseEntity<Boolean> podeCancelarInscricao(@PathVariable Long idInscricaoConta ) throws NegocioException, RecursoNaoEncontradoException {
        return ResponseEntity.ok(inscricaoService.podeCancelarInscricao(idInscricaoConta)) ;
    }

    
}
