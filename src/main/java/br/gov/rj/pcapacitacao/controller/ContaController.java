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
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaCursoFavoritoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaCursoFavoritoReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaCursoFavoritoRespDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaListDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaRespDto;
import br.gov.rj.pcapacitacao.model.dto.conta.TrocaSenhaReqDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoCatalogoDto;
import br.gov.rj.pcapacitacao.service.ContaService;
import br.gov.rj.pcapacitacao.service.UsuarioSessaoService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/conta")
@Data
public class ContaController {

	@Autowired
	private final ContaService service;

	@Autowired
	private final UsuarioSessaoService usuarioSessaoService;

	@PostMapping
	public ResponseEntity<ContaRespDto> incluir(@Valid @RequestBody ContaReqDto body) throws ApplicationException {
		return ResponseEntity.ok(service.incluir(body));
	}

	@PutMapping(path = "/{id}")
	public ResponseEntity<ContaRespDto> alterar(@PathVariable Long id, @Valid @RequestBody ContaReqDto body)
			throws ApplicationException {
		return ResponseEntity.ok(service.alterar(id, body));
	}

	@Secured("role_gerenciar_conta_habilitar_desabilitar")
	@PutMapping(path = "/habilitar/{id}")
	public ResponseEntity<Void> habilitar(@PathVariable Long id) throws ApplicationException {
		service.habilitar(id, true);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@PutMapping(path = "/{id}/perfis")
	public ResponseEntity<Void> adicionarPerfis(@PathVariable Long id, @RequestBody List<String> idPerfis)
			throws ApplicationException {
		service.adicionarPerfisConta(id, idPerfis);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@Secured("role_gerenciar_conta_habilitar_desabilitar")
	@PutMapping(path = "/desabilitar/{id}")
	public ResponseEntity<Void> desabilitar(@PathVariable Long id) throws ApplicationException {
		service.habilitar(id, false);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@Secured("role_gerenciar_conta_detalhes_conta")
	@GetMapping(path = "/{id}")
	public ResponseEntity<ContaRespDto> obterUsuario(@PathVariable Long id) throws ApplicationException {
		return ResponseEntity.ok(service.obterConta(id));
	}

	@GetMapping(path = "/cpf/{cpf}")
	public ResponseEntity<ContaRespDto> obterUsuario(@PathVariable String cpf) throws ApplicationException {
		return ResponseEntity.ok(service.obterConta(cpf));
	}

	@GetMapping(path = "/nome/{nomeUsuario}")
	public ResponseEntity<List<ContaRespDto>> consultarContaPorNomeUsuario(@PathVariable String nomeUsuario)
			throws ApplicationException {
		return ResponseEntity.ok(service.consultarContaPorNomeUsuario(nomeUsuario));
	}

	@GetMapping(path = "/perfis-mantenedores")
	public ResponseEntity<List<ContaRespDto>> listaContasPerfisMantenedores() throws ApplicationException {
		return ResponseEntity.ok(service.listaContasPerfisMantenedores());
	}

	@DeleteMapping(path = "/{id}")
	public ResponseEntity<Void> remover(@PathVariable Long id) throws ApplicationException {
		service.remover(id);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@Secured("role_gerenciar_conta_consultar")
	@GetMapping(path = "/pesquisar")
	public ResponseEntity<PageableRespDto<ContaListDto>> pesquisar(@Valid ContaFiltroDto filtro)
			throws ApplicationException {
		return ok(service.pesquisar(filtro));
	}

	@PutMapping(path = "/alterar-senha-usuario-logado")
	public ResponseEntity<Void> alterarSenha(@Valid @RequestBody TrocaSenhaReqDto body) throws ApplicationException {

		service.alterarSenha(usuarioSessaoService.obterUsuario(), body);

		return new ResponseEntity<Void>(HttpStatus.OK);
	}
	
	@PostMapping(path = "/curso-favorito")
	public ResponseEntity<Void> adicionarCursoFavorito(@Valid @RequestBody ContaCursoFavoritoReqDto body)
			throws ApplicationException {

		service.incluirCursoFavorito(body);

		return new ResponseEntity<Void>(HttpStatus.OK);

	}
	
	@DeleteMapping(path = "/curso-favorito")
	public ResponseEntity<Void> removerCursoFavorito(@Valid @RequestBody ContaCursoFavoritoReqDto body)
			throws ApplicationException {
		
		service.removerCursoFavorito(body.getIdConta(), body.getIdCurso());
		
		return new ResponseEntity<Void>(HttpStatus.OK);
	}
	
	@GetMapping(path = "/curso-favorito/listar")
	public ResponseEntity<PageableRespDto<CursoCatalogoDto>> listarContaCursoFavorito(@Valid ContaCursoFavoritoFiltroDto filtro) 
			throws ApplicationException {
		
		return ok(service.listarCursoFavorito(filtro));
		
	}
	
	@GetMapping(path = "/curso-favorito")
	public ResponseEntity<ContaCursoFavoritoRespDto> obterContaCursoFavorito(@Valid @RequestBody ContaCursoFavoritoReqDto body) 
			throws ApplicationException {
		
		return ResponseEntity.ok(service.obterContaCursoFavorito(body.getIdConta(), body.getIdCurso()));
		
	}

}
