package br.gov.rj.pcapacitacao.controller.pub;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosRespDto;
import br.gov.rj.pcapacitacao.service.QuemSomosService;
import lombok.Data;

@RestController
@RequestMapping("/pub/quemsomos")
@Data
public class QuemSomosPublicoController {
    @Autowired
    private QuemSomosService service;

    @GetMapping(path = "/listar")
    public ResponseEntity<List<QuemSomosRespDto>> pesquisarPublico() throws ApplicationException {
        return ResponseEntity.ok(service.listarPublico());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuemSomosRespDto> obter(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obter(id));
    }
}
