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
import br.gov.rj.pcapacitacao.model.dto.conta.ContaPerfilFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaPerfilListDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaPerfilRejeicaoReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.MeusPerfisFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.conta.PerfilLogadoReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.PerfilVinculoReqDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import br.gov.rj.pcapacitacao.service.ContaPerfilService;
import jakarta.validation.Valid;
import lombok.Data;

@RestController
@RequestMapping("/conta-perfil")
@Data
public class ContaPerfilController {

	@Autowired
	private final ContaPerfilService service;

	@Secured("role_moderacao_perfil_aprovar")
	@PutMapping(path = "/aprovar/{id}")
	public ResponseEntity<Void> alterar(@PathVariable Long id) throws ApplicationException {
		service.aprovar(id);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@Secured("role_moderacao_perfil_reprovar")
	@PutMapping(path = "/reprovar/{id}")
	public ResponseEntity<Void> reprovar(@PathVariable Long id, @Valid @RequestBody ContaPerfilRejeicaoReqDto body)
			throws ApplicationException {
		service.reprovar(id, body);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@PutMapping(path = "/habilitar/{id}")
	public ResponseEntity<Void> habilitar(@PathVariable Long id) throws ApplicationException {
		service.habilitar(id);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@PutMapping(path = "/desabilitar/{id}")
	public ResponseEntity<Void> desabilitar(@PathVariable Long id) throws ApplicationException {
		service.desabilitar(id);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@DeleteMapping(path = "/{id}")
	public ResponseEntity<Void> remover(@PathVariable Long id) throws ApplicationException {
		service.remover(id);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@Secured("role_moderacao_perfil_consultar")
	@GetMapping(path = "/pesquisar")
	public ResponseEntity<PageableRespDto<ContaPerfilListDto>> pesquisar(@Valid ContaPerfilFiltroDto filtro)
			throws ApplicationException {
		return ok(service.pesquisar(filtro));
	}

	@PostMapping("/trocar-perfil-logado")
	public ResponseEntity<Void> trocarPerfilLogado(@Valid @RequestBody PerfilLogadoReqDto body)
			throws ApplicationException {
		service.trocarPerfilLogado(body);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@GetMapping(path = "/listar-perfis-sem-vinculo/{idConta}")
	public ResponseEntity<List<PerfilDto>> obterPerfisSemVinculo(@PathVariable("idConta") Long idConta)
			throws ApplicationException {
		return ok(service.obterPerfisSemVinculo(idConta));
	}

	@GetMapping(path = "/pesquisar-meus-perfis")
	public ResponseEntity<PageableRespDto<ContaPerfilListDto>> pesquisarMeusPerfis(@Valid MeusPerfisFiltroDto filtro)
			throws ApplicationException {
		return ok(service.pesquisarMeusPerfis(filtro));
	}

	@Secured("role_moderacao_perfil_solicitar")
	@PostMapping("/incluir-vinculo-perfil")
	public ResponseEntity<Void> incluirVinculoPerfil(@Valid @RequestBody PerfilVinculoReqDto body)
			throws ApplicationException {
		service.incluirVinculoPerfil(body);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@Secured("role_moderacao_perfil_solicitar")
	@PostMapping("/incluir-vinculo-perfil-usuario-logado")
	public ResponseEntity<Void> incluirVinculoPerfilUsuarioLogado(@Valid @RequestBody PerfilLogadoReqDto body)
			throws ApplicationException {
		service.incluirVinculoPerfilUsuarioLogado(body);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

}
