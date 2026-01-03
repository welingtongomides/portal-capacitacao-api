package br.gov.rj.pcapacitacao.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.conta.PerfilLogadoReqDto;
import br.gov.rj.pcapacitacao.service.PerfilLogadoService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/perfillogado")
@Data
public class PerfilLogadoController {

	@Autowired
	private final PerfilLogadoService service;

	@PostMapping
	public ResponseEntity<Void> incluir(@Valid @RequestBody PerfilLogadoReqDto body) throws ApplicationException {
		service.incluir(body);
		return  new ResponseEntity<Void>(HttpStatus.OK);
	}

	

}
