package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.*;
import br.gov.rj.pcapacitacao.service.InscricaoService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("/inscricoes")
@Data
public class InscricaoController {
    @Autowired
    private InscricaoService inscricaoService;

    @PostMapping
    public ResponseEntity<InscricaoCursoRespDto> incluir(@Valid @RequestBody ItemInscricaoReqDto dto) throws ApplicationException {
        return ResponseEntity.ok(inscricaoService.incluir(dto.getIdConta(), dto.getIdTurma()));
    }

    @PostMapping("/{id}/cancelar")
    public ResponseEntity<InscricaoCursoRespDto> cancelar(@PathVariable("id") Long id, @Valid @RequestBody CancelamentoInscricaoReqDto cancelamento) throws ApplicationException {
        return ResponseEntity.ok(inscricaoService.cancelar(id, cancelamento));
    }

    @GetMapping(path = "/pesquisar")
    public ResponseEntity<PageableRespDto<InscricaoItemListRespDto>> pesquisar(@Valid InscricaoFiltroDto filtro) throws ApplicationException {
        return ok(inscricaoService.pesquisar(filtro));
    }
}
