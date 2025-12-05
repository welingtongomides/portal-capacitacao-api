package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.service.UsuarioSessaoService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@Data
public class UsuarioSessaoController {

    @Autowired
    private UsuarioSessaoService usuarioContextoService;

    @GetMapping("/me")
    public ResponseEntity<UsuarioSessaoDto> obterUsuarioLogado() throws Exception {
        return ResponseEntity.ok(usuarioContextoService.obterUsuarioLogado());
    }
}