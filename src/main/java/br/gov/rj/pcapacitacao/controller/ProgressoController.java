package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.aula.AulaRespDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoAulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.ProgressoCursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloRespDto;
import br.gov.rj.pcapacitacao.service.InscricaoService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/progresso")
@Data
public class ProgressoController {
    @Autowired
    private final InscricaoService inscricaoService;

    @PostMapping("/{id}/iniciar")
    public ResponseEntity<Boolean> iniciar(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        inscricaoService.iniciarCurso(id);
        return ResponseEntity.ok(Boolean.TRUE);
    }

    @PostMapping("/{id}/registraraula")
    public ResponseEntity<Boolean> registrarAula(@PathVariable("id") Long id, @Valid @RequestBody InscricaoAulaReqDto dto) throws RecursoNaoEncontradoException {
        inscricaoService.registrarAula(dto);
        return ResponseEntity.ok(Boolean.TRUE);
    }

    @GetMapping("/aulas/modulo/{id}")
    public ResponseEntity<List<AulaRespDto>> obterAulas(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(inscricaoService.obterAulas(id));
    }

    @PostMapping("/{id}/registraravaliacao")
    public ResponseEntity<Boolean> registrarAvaliacao(@PathVariable("id") Long id) {
        return ResponseEntity.ok(Boolean.TRUE);
    }

    @GetMapping("/{id}/listar")
    public ResponseEntity<ProgressoCursoRespDto> obterProgressoCurso(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(inscricaoService.obterProgressoCurso(id));
    }
}
