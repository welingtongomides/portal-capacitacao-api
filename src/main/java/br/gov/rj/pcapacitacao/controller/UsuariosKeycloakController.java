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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioKeyCloakDto;
import br.gov.rj.pcapacitacao.service.UsuarioKeyCloakService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/usuarios-keycloak")
@Data
public class UsuariosKeycloakController {

	@Autowired
	private final UsuarioKeyCloakService service;

	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> incluir(@Valid @RequestBody UsuarioKeyCloakDto body) throws ApplicationException {
		return ResponseEntity.ok(service.incluir(body));
	}

	@PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Boolean> alterar(@Valid @RequestBody UsuarioKeyCloakDto body) throws ApplicationException {
		return ResponseEntity.ok(service.atualizar(body));
	}

	@GetMapping(path = "/paginado", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<PageableRespDto<UsuarioKeyCloakDto>> pesquisar(
			@RequestParam(name = "pageNumber", required = true) Integer pageNumber,
			@RequestParam(name = "pageSize", required = true) Integer pageSize,
			@RequestParam(name = "usuario", required = false) String usuario) {
		return ResponseEntity.ok(service.pesquisar(pageNumber, pageSize, usuario));
	}

	@DeleteMapping(path = "/{id}")
	public ResponseEntity<Void> remover(@PathVariable("id") String id) throws ApplicationException {
		service.remover(id);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@GetMapping(path = "/{id}")
	public ResponseEntity<UsuarioKeyCloakDto> obterUsuario(@PathVariable("id") String id) throws ApplicationException {
		return ResponseEntity.ok(service.obterUsuario(id));
	}

	@PutMapping(path = "/reset/{id}")
	public ResponseEntity<Void> reset(@PathVariable("id") String id) throws ApplicationException {
		service.resetSenha(id);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@GetMapping(path = "/info")
	public ResponseEntity<UsuarioKeyCloakDto> info() throws ApplicationException {
		return ResponseEntity.ok(service.userInfo());
	}

}
