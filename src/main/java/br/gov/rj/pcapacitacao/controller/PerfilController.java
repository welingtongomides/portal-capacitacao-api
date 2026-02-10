package br.gov.rj.pcapacitacao.controller;

import static org.springframework.http.ResponseEntity.ok;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.FuncionalidadeDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilReqDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PermissaoDto;
import br.gov.rj.pcapacitacao.service.PerfilService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/perfil")
@Data
public class PerfilController {

	@Autowired
	private final PerfilService service;

	@GetMapping(path = "/listar")
	public ResponseEntity<List<PerfilDto>> listarPerfis() {
		return ResponseEntity.ok(service.listarPerfis());
	}

	@GetMapping(path = "/{id}")
	public ResponseEntity<PerfilDto> obter(@PathVariable String id) throws RecursoNaoEncontradoException {
		return ResponseEntity.ok(service.obter(id));
	}
	
	@GetMapping(path = "/pesquisar")
	@Secured("role_perfil_consultar")
	public ResponseEntity<PageableRespDto<PerfilDto>> pesquisar(@Valid PerfilFiltroDto filtro)
			throws ApplicationException {
		return ok(service.pesquisar(filtro));
	}
	
	@GetMapping(path = "/funcionalidades")
	public ResponseEntity<List<FuncionalidadeDto>> listarFuncionalidades() {
		return ResponseEntity.ok(service.listarFuncionalidades());
	}

	@GetMapping(path = "/{id}/funcionalidades")
	public ResponseEntity<List<FuncionalidadeDto>> listarFuncionalidadesPerfil(@PathVariable String id)
			throws ApplicationException {
		return ResponseEntity.ok(service.listarFuncionalidadesPerfil(id));
	}

//	@GetMapping(path = "/permissoes")
//	public ResponseEntity<List<PermissaoDto>> listarTodasPermissoes() {
//		return ResponseEntity.ok(service.listarTodasPermissoes());
//	}

	@GetMapping("/{id}/permissoes")
	public ResponseEntity<List<PermissaoDto>> listarPermissoesPerfil(@PathVariable String id)
			throws ApplicationException {
		return ResponseEntity.ok(service.listarPermissoesPerfil(id));
	}

//	@GetMapping(path = "/nome/{nome}")
//	public ResponseEntity<List<PerfilDto>> listarPerfis(@PathVariable String nome) {
//		return ResponseEntity.ok(service.listarPerfis(nome));
//	}


	@PostMapping
	@Secured("role_perfil_incluir")
	public ResponseEntity<Void> incluir(@Valid @RequestBody PerfilReqDto body) throws ApplicationException {
		service.incluir(body);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@PutMapping(path = "/{id}")
	@Secured("role_perfil_alterar")
	public ResponseEntity<Void> alterar(@PathVariable String id, @Valid @RequestBody PerfilReqDto body)
			throws ApplicationException {
		service.alterar(id, body);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	@Secured("role_perfil_excluir")
	public ResponseEntity<Void> removerPerfil(@PathVariable String id) throws ApplicationException {
		service.removerPerfil(id);
		return ResponseEntity.ok().build();
	}

}
