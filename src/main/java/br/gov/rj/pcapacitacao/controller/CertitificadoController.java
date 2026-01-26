package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.service.CertificadoService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/certificado")
@Data
public class CertitificadoController {
    @Autowired
    CertificadoService certificadoService;

    @PostMapping("/gerar/{id}")
    public ResponseEntity<Resource> gerar(@PathVariable("id") Long id) throws Exception {
        return montarResource(certificadoService.gerar(id));
    }

    @GetMapping("/obter/{id}")
    public ResponseEntity<Resource> obter(@PathVariable("id") Long id) {
        return montarResource(certificadoService.obter(id));
    }

    private ResponseEntity<Resource> montarResource(ByteArrayResource byteArrayResource) {
       // ByteArrayResource byteArrayResource = new ByteArrayResource(bytes);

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
