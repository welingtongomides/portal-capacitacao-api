package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.*;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.service.InscricaoService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<Void> cancelar(@PathVariable("id") Long id, @Valid @RequestBody CancelamentoInscricaoReqDto cancelamento) throws ApplicationException {
        inscricaoService.cancelar(id, cancelamento);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/cancelaradm")
    public ResponseEntity<Void> cancelar(@PathVariable("id") Long id) throws ApplicationException {
        inscricaoService.cancelarPeloAdm(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/aprovar")
    public ResponseEntity<Void> aprovar(@Valid @RequestBody AnaliseInscricaoReqDto dto) throws NegocioException, RecursoNaoEncontradoException {
        inscricaoService.aprovarInscricao(dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/reprovar")
    public ResponseEntity<Void> reprovar(@Valid @RequestBody AnaliseInscricaoReqDto dto) throws NegocioException, RecursoNaoEncontradoException, ApplicationException {
        inscricaoService.reprovarInscricao(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping(path = "/pesquisar")
    public ResponseEntity<PageableRespDto<InscricaoItemListRespDto>> pesquisar(@Valid InscricaoFiltroDto filtro) throws ApplicationException {
        return ResponseEntity.ok(inscricaoService.pesquisar(filtro));
    }

    @GetMapping("{id}")
    public ResponseEntity<InscricaoCursoRespDto> obter(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(inscricaoService.obter(id));
    }
}
