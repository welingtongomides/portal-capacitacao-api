package br.gov.rj.pcapacitacao.controller.pub;

import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.certificado.CertificadoRespDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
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

    @GetMapping("/obter/{controle}")
    public ResponseEntity<CertificadoRespDto> obter(@PathVariable("controle") String controle) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(certificadoService.obter(controle));
    }

    @GetMapping("/obtercertificado/{id}")
    @Secured("role_certificados_emitir_certificados")
    public ResponseEntity<Resource> gerar(@PathVariable Long id) throws Exception {
        return montarResource(certificadoService.gerarCertificado(id));
    }

    private ResponseEntity<Resource> montarResource(ByteArrayResource byteArrayResource ) {
        return ResponseEntity
                .ok()
                .header(org.springframework.http.HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=certificado.pdf")
                .header(org.springframework.http.HttpHeaders.CACHE_CONTROL, "no-cache, no-store, must-revalidate")
                .header(org.springframework.http.HttpHeaders.PRAGMA, "no-cache")
                .header(HttpHeaders.EXPIRES, "0")
                .contentLength(byteArrayResource.contentLength())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(byteArrayResource);
    }
}
