package br.gov.rj.pcapacitacao.controller;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.service.ArquivoService;
import lombok.Data;

@RestController
@RequestMapping("/arquivo")
@Data
public class ArquivoController {

    @Autowired
    private final ArquivoService service;

    @PostMapping(value = "/pre-upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> enviaArquivosPreUpload(@RequestParam("arquivos") List<MultipartFile> arquivos) throws ApplicationException {
        List<ArquivoRespDto> uploadArquivoResponse = service.enviaArquivosPreUpload(arquivos);
        return ResponseEntity.status(HttpStatus.CREATED).body(uploadArquivoResponse);
    }

    @PostMapping(value = "/pre-upload-individual")
    public ResponseEntity<?> enviarArquivos(@RequestParam("arquivo") MultipartFile arquivo) throws ApplicationException {
        ArquivoRespDto uploadArquivoResponse = service.enviarArquivo(arquivo);
        return ResponseEntity.status(HttpStatus.CREATED).body(uploadArquivoResponse);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<ArquivoRespDto> obterArquivo(@PathVariable("id") Long id) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(service.obterArquivo(id));
    }

    @GetMapping(path = "/preview/{id}", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public ResponseEntity<byte[]> preview(@PathVariable("id") Long id) throws ApplicationException {
        ArquivoEntity arquivoEntity = service.obterArquivoEntidade(id);

        HttpHeaders headers = new HttpHeaders();

        // Se a entidade não tiver contentType, tentar detectar automaticamente
        String contentType = arquivoEntity.getContentType();
        if (contentType == null || contentType.isBlank()) {
            try {
                contentType = URLConnection.guessContentTypeFromStream(
                        new ByteArrayInputStream(arquivoEntity.getArquivo())
                );
            } catch (IOException e) {
                contentType = null;
            }
        }

        // Se ainda não conseguir descobrir, usa o padrão
        if (contentType == null || contentType.isBlank()) {
            contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
        }

        headers.setContentType(MediaType.parseMediaType(contentType));

        return new ResponseEntity<>(arquivoEntity.getArquivo(), headers, HttpStatus.OK);
    }

    @GetMapping(path = "/download/{id}")
    public ResponseEntity<Resource> dowloadArquivo(@PathVariable("id") Long id) throws ApplicationException {
        return getResource(id);
    }

    private ResponseEntity<Resource> getResource(@PathVariable("id") Long id) throws ApplicationException {
        ArquivoEntity arquivoEntity = service.obterArquivoEntidade(id);
        ByteArrayResource byteArrayResource = new ByteArrayResource(arquivoEntity.getArquivo());

        return ResponseEntity
                .ok()
                .header(org.springframework.http.HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + arquivoEntity.getNome())
                .header(org.springframework.http.HttpHeaders.CACHE_CONTROL, "no-cache, no-store, must-revalidate")
                .header(org.springframework.http.HttpHeaders.PRAGMA, "no-cache")
                .header(HttpHeaders.EXPIRES, "0")
                .contentLength(byteArrayResource.contentLength())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(byteArrayResource);
    }
}
