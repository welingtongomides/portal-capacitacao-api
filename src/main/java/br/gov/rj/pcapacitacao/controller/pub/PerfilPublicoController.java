package br.gov.rj.pcapacitacao.controller.pub;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import br.gov.rj.pcapacitacao.service.PerfilService;
import lombok.Data;

@RestController
@RequestMapping("/pub/perfil")
@Data
public class PerfilPublicoController {

	@Autowired
	private final PerfilService service;

	@GetMapping(path = "/listar")
	public ResponseEntity<List<PerfilDto>> listarPerfis() {
		return ResponseEntity.ok(service.listarPerfis());
	}

}
