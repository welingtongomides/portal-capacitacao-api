package br.gov.rj.pcapacitacao.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.ArquivoDownloadDto;
import br.gov.rj.pcapacitacao.model.dto.ArquivoReqDto;
import br.gov.rj.pcapacitacao.model.dto.ArquivoRespDto;
import br.gov.rj.pcapacitacao.service.ArquivoService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/arquivo")
@Data
public class ArquivoController {

	@Autowired
	private final ArquivoService service;

	@PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ArquivoRespDto> alterar(@Valid @RequestBody ArquivoReqDto body) throws ApplicationException {
		return ResponseEntity.ok(service.alterar(body));
	}

	@GetMapping(path = "/quemsomos-bloco-listar/{idBlocoQuemSomos}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<ArquivoRespDto>> listar(@PathVariable("idBlocoQuemSomos") Long idBlocoQuemSomos)
			throws ApplicationException {
		return ResponseEntity.ok(service.listarArquivosQuemSomosBloco(idBlocoQuemSomos));
	}

	@GetMapping(path = "/download/{idArquivo}")
	public ResponseEntity<Resource> obterArquivo(@PathVariable("idArquivo") Long idArquivo)
			throws ApplicationException {
		ArquivoDownloadDto arquivo = service.obterArquivo(idArquivo);

		// Determina o content type baseado na extensão do nome do arquivo
		String contentType;
		try {
			contentType = Files.probeContentType(Paths.get(arquivo.getNome()));
			if (contentType == null) {
				contentType = "application/octet-stream"; // fallback genérico
			}
		} catch (IOException e) {
			contentType = "application/octet-stream";
		}

		HttpHeaders header = new HttpHeaders();
		header.add(HttpHeaders.CONTENT_DISPOSITION,
				"attachment; filename=\"" + arquivo.getNome().replace(",", "_") + "\"");
		header.add("Cache-Control", "no-cache, no-store, must-revalidate");
		header.add("Pragma", "no-cache");
		header.add("Expires", "0");

		ByteArrayResource resource = new ByteArrayResource(arquivo.getArquivo());

		return ResponseEntity.ok().headers(header).contentLength(arquivo.getArquivo().length)
				.contentType(MediaType.parseMediaType(contentType)).body(resource);
	}

	@DeleteMapping(path = "/{id}")
	public ResponseEntity<Void> remover(@PathVariable("id") Long id) throws ApplicationException {
		service.remover(id);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

}
