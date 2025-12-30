package br.gov.rj.pcapacitacao.controller.pub;

import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemListRespDto;
import br.gov.rj.pcapacitacao.service.AvisoService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("/pub/avisos")
@Data
public class AvisoPublicoController {
    @Autowired
    private final AvisoService avisoService;

    @GetMapping(path = "/listar")
    public ResponseEntity<List<AvisoItemListRespDto>> listar() {
        return ok(avisoService.listar());
    }
}
