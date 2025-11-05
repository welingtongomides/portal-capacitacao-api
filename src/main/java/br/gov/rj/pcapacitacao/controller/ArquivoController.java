package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
import br.gov.rj.pcapacitacao.model.enums.ValidacaoTipoEnum;
import br.gov.rj.pcapacitacao.service.ArquivoService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/arquivo")
@Data
public class ArquivoController {

    @Autowired
    private final ArquivoService service;

    @PostMapping(value = "/pre-upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> enviaArquivosPreUpload(@RequestParam("arquivos") List<MultipartFile> arquivos,
                                                    @RequestParam("tipoArquivo") @ValidacaoTipoEnum(TipoArquivoEnum.class) Integer tipoArquivo) throws ApplicationException {
        List<ArquivoRespDto> uploadArquivoResponse = service.enviaArquivosPreUpload(arquivos, tipoArquivo);
        return ResponseEntity.status(HttpStatus.CREATED).body(uploadArquivoResponse);
    }

    @PostMapping(value = "/pre-upload-individual", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> enviarArquivos(@RequestPart("arquivo") List<MultipartFile> arquivo) throws ApplicationException {
        ArquivoRespDto uploadArquivoResponse = service.enviarArquivo(arquivo);
        return ResponseEntity.status(HttpStatus.CREATED).body(uploadArquivoResponse);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<ArquivoRespDto> obterArquivo(@PathVariable("id") Long id) throws ApplicationException {
        return ResponseEntity.status(HttpStatus.OK).body(service.obterArquivo(id));
    }

    @GetMapping(path = "/download/{idArquivo}")
    public ResponseEntity<Resource> dowloadArquivo(@PathVariable("idArquivo") Long idArquivo) throws ApplicationException {
        ArquivoEntity arquivoEntity = service.obterArquivoEntidade(idArquivo);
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
