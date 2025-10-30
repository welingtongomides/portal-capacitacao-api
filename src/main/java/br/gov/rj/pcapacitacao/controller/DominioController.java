package br.gov.rj.pcapacitacao.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.dominio.DominioDto;
import br.gov.rj.pcapacitacao.service.DominioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/dominio")
public class DominioController {

	private final DominioService dominioService;

	@GetMapping()
	@Operation(summary = "Retorna a lista de Domínios.")
	public ResponseEntity<List<String>> listarDominio() {
		return ResponseEntity.ok(dominioService.listarTodosDominios());
	}

	@GetMapping(value = "/{chave}")
	@Operation(summary = "Retorna o Domínio por sua chave.")
	public ResponseEntity<List<DominioDto>> listarDominio(
			@Parameter(description = "A chave do domínio.", required = true) @PathVariable(name = "chave") String chave)
			throws RecursoNaoEncontradoException {

		return ResponseEntity.ok(dominioService.getDominioPorChave(chave));
	}

	@GetMapping(value = "/{chave}/{codigo}")
	@Operation(summary = "Retorna um item do domínio pela chave e código passado.")
	public ResponseEntity<DominioDto> getItem(
			@Parameter(description = "A chave do domínio.", required = true) @PathVariable(name = "chave") String chave,
			@Parameter(description = "O código do item.", required = true) @PathVariable(name = "codigo") String codigo)
			throws RecursoNaoEncontradoException {
		return ResponseEntity.ok(dominioService.getDominioPorCodigo(chave, codigo));
	}

}
