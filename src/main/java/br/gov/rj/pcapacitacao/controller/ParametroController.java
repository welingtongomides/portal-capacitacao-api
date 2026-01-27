package br.gov.rj.pcapacitacao.controller;

import static org.springframework.http.ResponseEntity.ok;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.parametros.ParametroReqDto;
import br.gov.rj.pcapacitacao.model.dto.parametros.ParametroRespDto;
import br.gov.rj.pcapacitacao.service.ParametroService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/parametros")
@Data
public class ParametroController {

	@Autowired
	private final ParametroService parametroService;

	@GetMapping(path = "/{sigla}")
	@Secured("role-configuracoes-view")
	public ResponseEntity<ParametroRespDto> obter(@PathVariable("sigla") String sigla) throws ApplicationException {
		return ok(parametroService.obter(sigla));
	}

	@PutMapping
	@Secured("role-configuracoes-view")
	public ResponseEntity<List<ParametroRespDto>> salvar(@Valid @RequestBody List<ParametroReqDto> dtos)
			throws ApplicationException {
		return ResponseEntity.ok(parametroService.salvar(dtos));
	}

	@GetMapping(path = "/listar")
	@Secured("role-configuracoes-view")
	public ResponseEntity<List<ParametroRespDto>> listar() {
		return ok(parametroService.listar());
	}

}
