package br.gov.rj.pcapacitacao.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
@RequestMapping("/conta")
@Data
public class ContaController {

	@Autowired
	private final ContaService service;

	@PostMapping
	public ResponseEntity<ContaRespDto> incluir(@Valid @RequestBody ContaReqDto body) throws ApplicationException {
		return ResponseEntity.ok(service.incluir(body));
	}

	@PutMapping(path = "/{id}")
	public ResponseEntity<ContaRespDto> alterar(@PathVariable Long id, @Valid @RequestBody ContaReqDto body) throws ApplicationException {
		return ResponseEntity.ok(service.alterar(id, body));
	}

	@PutMapping(path = "/habilitar/{idKeyCloak}/{habilitado}")
	public ResponseEntity<Void> habilitar(@PathVariable String idKeyCloak, @PathVariable Boolean habilitado) throws ApplicationException {
		service.habilitar(idKeyCloak, habilitado);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@GetMapping(path = "/id/{id}")
	public ResponseEntity<ContaRespDto> obterUsuario(@PathVariable Long id) throws ApplicationException {
		return ResponseEntity.ok(service.obterConta(id));
	}

	@GetMapping(path = "/{cpf}")
	public ResponseEntity<ContaRespDto> obterUsuario(@PathVariable String cpf) throws ApplicationException {
		return ResponseEntity.ok(service.obterConta(cpf));
	}
	
	@DeleteMapping(path = "/{id}")
	public ResponseEntity<Void> remover(@PathVariable Long id) throws ApplicationException {
		service.remover(id);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}



}
