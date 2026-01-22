package br.gov.rj.pcapacitacao.controller.pub;

import br.gov.rj.pcapacitacao.service.CertificadoService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pub/certificado")
@Data
public class CertificadoPublicoController {
    @Autowired
    CertificadoService certificadoService;

    @GetMapping("/validar/{cpf}/{controle}")
    public ResponseEntity<String> validar(@PathVariable("cpf") String cpf, @PathVariable("cpf") String controle) {
        return ResponseEntity.ok(certificadoService.validar(cpf, controle));
    }
}
