package br.gov.rj.pcapacitacao.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PermissaoDto;
import br.gov.rj.pcapacitacao.service.PerfilKeycloakService;
import lombok.Data;

@RestController
@RequestMapping("/perfis-keycloak")
@Data
public class PerfilKeycloakController {

	@Autowired
	private PerfilKeycloakService perfilService;

	@GetMapping
	public ResponseEntity<List<PerfilDto>> listarPerfis() {
		return ResponseEntity.ok(perfilService.listarPerfis());
	}

	@PostMapping
	public ResponseEntity<String> criarPerfil(@RequestParam String nome) throws ApplicationException {
		return ResponseEntity.status(HttpStatus.CREATED).body(perfilService.criarPerfil(nome));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Void> alterarPerfil(@PathVariable("id") String id, @RequestParam String nome)
			throws ApplicationException {
		perfilService.alterarPerfil(id, nome);
		return ResponseEntity.ok().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> removerPerfil(@PathVariable("id") String id) throws ApplicationException {
		perfilService.removerPerfil(id);
		return ResponseEntity.ok().build();
	}

	@PostMapping("/{perfilId}/usuario/{userId}")
	public ResponseEntity<Void> vincularUsuarioPerfil(@PathVariable String perfilId, @PathVariable String userId)
			throws ApplicationException {

		perfilService.vincularUsuarioPerfil(userId, perfilId);
		return ResponseEntity.ok().build();
	}

	@DeleteMapping("/usuario/{userId}/perfil/{perfilId}")
	public ResponseEntity<Void> removerPerfilDoUsuario(@PathVariable String userId, @PathVariable String perfilId)
			throws ApplicationException {

		perfilService.removerPerfilDoUsuario(userId, perfilId);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/usuario/{userId}")
	public ResponseEntity<List<PerfilDto>> listarPerfisDoUsuario(@PathVariable String userId)
			throws ApplicationException {

		return ResponseEntity.ok(perfilService.listarPerfisDoUsuario(userId));
	}

	@GetMapping("/{perfilId}/permissoes")
	public ResponseEntity<List<PermissaoDto>> listarPermissoesPerfil(@PathVariable String perfilId)
			throws ApplicationException {

		return ResponseEntity.ok(perfilService.listarPermissoesPerfil(perfilId));
	}

	@GetMapping("/permissoes")
	public ResponseEntity<List<PermissaoDto>> listarTodasPermissoes() {
		return ResponseEntity.ok(perfilService.listarTodasPermissoes());
	}

	@PostMapping("/{perfilId}/permissao")
	public ResponseEntity<Void> adicionarPermissaoPerfil(@PathVariable String perfilId, @RequestParam String permissao)
			throws ApplicationException {

		perfilService.adicionarPermissaoPorNomePerfil(perfilId, permissao);
		return ResponseEntity.ok().build();
	}

	@PostMapping("/{perfilId}/permissoes")
	public ResponseEntity<Void> adicionarVariasPermissoesPerfil(@PathVariable String perfilId,
			@RequestBody List<String> permissoes) throws ApplicationException {

		perfilService.adicionarVariasPermissoesPorNomePerfil(perfilId, permissoes);
		return ResponseEntity.ok().build();
	}
}
