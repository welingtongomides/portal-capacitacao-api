package br.gov.rj.pcapacitacao.config.auditoria;

import org.hibernate.envers.RevisionListener;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.model.entity.CustomRevisionEntity;
import br.gov.rj.pcapacitacao.service.UsuarioSessaoService;

public class UserRevisionListener implements RevisionListener{

	private static final String USUARIO_PUBLICO = "USUARIO_CADASTRO";
	
	@Override
	public void newRevision(Object revisionEntity) {

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		CustomRevisionEntity rev = (CustomRevisionEntity) revisionEntity;

		if (auth != null && auth.isAuthenticated()) {

			UsuarioSessaoService usuarioSessaoService = BeanUtil.getBean(UsuarioSessaoService.class);
			try {
				UsuarioSessaoDto usuarioSessaoDto = usuarioSessaoService.obterUsuario();
				
				if (usuarioSessaoDto.getIdConta() != null) {
					rev.setIdConta(usuarioSessaoDto.getIdConta());
					rev.setIdKeyCloak(usuarioSessaoDto.getIdKeycloak());
					rev.setNomeUsuario(usuarioSessaoDto.getNomeCompleto());
					rev.setCpf(usuarioSessaoDto.getCpf());
				} else {
					rev.setNomeUsuario(USUARIO_PUBLICO);
				}
				
			} catch (ApplicationException e) {
				rev.setNomeUsuario(USUARIO_PUBLICO);
			}

		} else {
			rev.setNomeUsuario(USUARIO_PUBLICO);
		}
	}
}
