package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.model.dto.painel.PainelAdmDto;
import br.gov.rj.pcapacitacao.model.dto.painel.PainelFiltroDto;
import br.gov.rj.pcapacitacao.service.PainelService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/painel")
@Data
public class PainelController {
    @Autowired
    PainelService painelService;

    @GetMapping("/admin")
    public ResponseEntity<PainelAdmDto> obterPainelAdmin(PainelFiltroDto filtro) {
        return ResponseEntity.ok(painelService.obterDadosPainelAdmin(filtro));
    }
}
