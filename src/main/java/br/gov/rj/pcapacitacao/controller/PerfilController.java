package br.gov.rj.pcapacitacao.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.model.dto.perfil.FuncionalidadeDto;
import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import br.gov.rj.pcapacitacao.service.PerfilService;
import lombok.Data;

@RestController
@RequestMapping("/perfil")
@Data
public class PerfilController {

	@Autowired
	private final PerfilService service;

	@GetMapping
	public ResponseEntity<List<PerfilDto>> listarPerfis() {
		return ResponseEntity.ok(service.listarPerfis());
	}
	
	@GetMapping(path = "/funcionalidades")
	public ResponseEntity<List<FuncionalidadeDto>> litarFuncionalidades() {
		return ResponseEntity.ok(service.litarFuncionalidades());
	}
	
	@GetMapping(path = "/nome/{nome}")
	public ResponseEntity<List<PerfilDto>> listarPerfis(@PathVariable String nome)  {
		return ResponseEntity.ok(service.listarPerfis(nome));
	}
}
