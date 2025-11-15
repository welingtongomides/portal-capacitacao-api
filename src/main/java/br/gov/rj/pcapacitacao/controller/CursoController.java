package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.CursoTipologiaRespDto;
import br.gov.rj.pcapacitacao.service.CursoService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/cursos")
@Data
public class CursoController {
    @Autowired
    private CursoService cursoService;

    @GetMapping(path = "/tipologia/{id}")
    public ResponseEntity<List<CursoTipologiaRespDto>> obter(@PathVariable("id") Long id) throws ApplicationException {
        return ResponseEntity.ok(cursoService.obterCursoPorTipologia(id));
    }
}
