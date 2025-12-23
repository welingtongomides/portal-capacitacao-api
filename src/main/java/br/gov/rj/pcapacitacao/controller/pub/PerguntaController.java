package br.gov.rj.pcapacitacao.controller.pub;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteItemRespDto;
import br.gov.rj.pcapacitacao.service.PerguntaFrequenteService;
import lombok.Data;

@RestController
@RequestMapping("/pub/perguntas")
@Data
public class PerguntaController {
    @Autowired
    private final PerguntaFrequenteService perguntaService;

    @GetMapping(path = "/listar")
    public ResponseEntity<List<PerguntaFrequenteItemRespDto>> listar() {
        return ResponseEntity.ok(perguntaService.listar());
    }
}
