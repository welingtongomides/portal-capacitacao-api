package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosRespDto;
import br.gov.rj.pcapacitacao.service.QuemSomosService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pub/quemsomos")
@Data
public class QuemSomosPublicoController {@Autowired
    private QuemSomosService service;

    @GetMapping(path = "/listar")
    public ResponseEntity<PageableRespDto<QuemSomosDto>> pesquisarPublico() {
        QuemSomosFiltroDto quemSomosFiltroDto = new QuemSomosFiltroDto();
        quemSomosFiltroDto.setPageSize(10);
        quemSomosFiltroDto.setPageNumber(1);
        quemSomosFiltroDto.setPublicado(true);
        return ResponseEntity.ok(service.pesquisar(quemSomosFiltroDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuemSomosRespDto> obter(@PathVariable("id") Long id) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obter(id));
    }


}
