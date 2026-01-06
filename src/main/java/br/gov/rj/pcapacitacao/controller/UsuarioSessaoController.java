package br.gov.rj.pcapacitacao.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioFilterDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioRespDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.service.UsuarioSessaoService;
import lombok.Data;

@RestController
@RequestMapping("/usuario")
@Data
public class UsuarioSessaoController {

    @Autowired
    private UsuarioSessaoService usuarioSessaoService;

    @GetMapping("/me")
    public ResponseEntity<UsuarioSessaoDto> obterUsuarioLogado() throws Exception {
        return ResponseEntity.ok(usuarioSessaoService.obterUsuario());
    }

    @GetMapping(path = "/pesquisar")
    public ResponseEntity<List<UsuarioRespDto>> pesquisar(UsuarioFilterDto filtro) throws ApplicationException {
        return ResponseEntity.ok(usuarioSessaoService.pesquisar(filtro));
    }
}