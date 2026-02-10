package br.gov.rj.pcapacitacao.controller.pub;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaRespDto;
import br.gov.rj.pcapacitacao.service.ContaService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/pub/conta")
@Data
public class ContaPublicoController {

	@Autowired
	private final ContaService service;

	@PostMapping
	public ResponseEntity<ContaRespDto> incluir(@Valid @RequestBody ContaReqDto body) throws ApplicationException {
		return ResponseEntity.ok(service.incluir(body));
	}

	
}
