package br.gov.rj.pcapacitacao.controller;

import java.util.List;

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

import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.curso.MeusCertificadosReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoItemListRespDto;
import br.gov.rj.pcapacitacao.service.CertificadoService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/certificado")
@Data
public class CertificadoController {
    @Autowired
    private CertificadoService certificadoService;

    @PostMapping("/gerar/{id}")
    @Secured("role_certificados_emitir_certificados")
    public ResponseEntity<Resource> gerar(@PathVariable Long id) throws Exception {
        return montarResource(certificadoService.gerarCertificado(id));
    }

    @GetMapping("/meus-certificados")
    @Secured("role_certificados_consultar_porfolio_de_certificados")
    public ResponseEntity<List<InscricaoItemListRespDto>> obterMeusCertificados(@Valid MeusCertificadosReqDto dto) throws NegocioException {
        return ResponseEntity.ok(certificadoService.obterMeusCertificados(dto));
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
