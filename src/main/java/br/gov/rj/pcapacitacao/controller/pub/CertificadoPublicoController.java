package br.gov.rj.pcapacitacao.controller.pub;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.service.CertificadoService;
import lombok.Data;

@RestController
@RequestMapping("/pub/certificado")
@Data
public class CertificadoPublicoController {
    @Autowired
    private CertificadoService certificadoService;

    @GetMapping("/validar/{controle}")
    public ResponseEntity<Boolean> validar(@PathVariable("controle") String controle) {
        return ResponseEntity.ok(certificadoService.validar(controle));
    }
}
