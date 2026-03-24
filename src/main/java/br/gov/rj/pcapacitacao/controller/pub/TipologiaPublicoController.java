package br.gov.rj.pcapacitacao.controller.pub;

import static org.springframework.http.ResponseEntity.ok;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaItemListRespDto;
import br.gov.rj.pcapacitacao.service.TipologiaCursoService;
import lombok.Data;

@RestController
@RequestMapping("/pub/tipologias")
@Data
public class TipologiaPublicoController {
    @Autowired
    private final TipologiaCursoService tipologiaCursoService;

    @GetMapping(path = "/listar")
    public ResponseEntity<List<TipologiaItemListRespDto>> listar() {
        return ok(tipologiaCursoService.listar());
    }
}
