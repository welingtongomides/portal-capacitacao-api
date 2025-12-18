package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemRespDto;
import br.gov.rj.pcapacitacao.service.TrilhaAprendizagemService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("/pub/trilhas")
@Data
public class TrilhaExternoController {
    @Autowired
    private final TrilhaAprendizagemService trilhaService;

    @GetMapping(path = "/{id}")
    public ResponseEntity<TrilhaAprendizagemRespDto> obter(@PathVariable("id") Long id) throws ApplicationException {
        return ok(trilhaService.obter(id));
    }

    @GetMapping(path = "/pesquisar")
    public ResponseEntity<PageableRespDto<TrilhaAprendizagemItemRespDto>> pesquisar(@Valid TrilhaAprendizagemFiltroDto filtro) {
        return ok(trilhaService.pesquisarExterno(filtro));
    }
}
