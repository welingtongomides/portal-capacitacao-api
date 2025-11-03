package br.gov.rj.pcapacitacao.controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.QuemSomosDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosReqDto;
import br.gov.rj.pcapacitacao.service.QuemSomosService;
import lombok.Data;

@RestController
@RequestMapping("/quem-somos")
@Data
public class QuemSomosController {

	@Autowired
	private final QuemSomosService service;
	
	@GetMapping(path = "/paginado", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<PageableRespDto<QuemSomosDto>> pesquisar(
				@RequestParam(name = "pageNumber", required = true) Integer pageNumber,
				@RequestParam(name = "pageSize", required = true) Integer pageSize,
				@RequestParam(name = "titulo", required = false) String titulo,
				@RequestParam(name = "descricao", required = false) String descricao,
				@RequestParam(name = "publicado", required = false) Boolean publicado
			)
			throws ApplicationException {
		return ResponseEntity.ok(service.pesquisar(pageNumber, pageSize, titulo, descricao, publicado));
	}
	
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<Void> salvar(@RequestPart("dto") QuemSomosReqDto dto,
			@RequestParam Map<String, MultipartFile> arquivos) throws IOException, ApplicationException {

		service.salvar(dto, arquivos);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}

}
