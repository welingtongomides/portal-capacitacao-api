package br.gov.rj.pcapacitacao.config.auditoria;

import org.hibernate.envers.RevisionListener;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.model.entity.CustomRevisionEntity;
import br.gov.rj.pcapacitacao.service.UsuarioSessaoService;

public class UserRevisionListener implements RevisionListener{

	private static final String USUARIO_PUBLICO = "Público";
	
	@Override
	public void newRevision(Object revisionEntity) {

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		CustomRevisionEntity rev = (CustomRevisionEntity) revisionEntity;

		if (auth != null && auth.isAuthenticated()) {

			UsuarioSessaoService usuarioSessaoService = BeanUtil.getBean(UsuarioSessaoService.class);
			try {
				UsuarioSessaoDto usuarioSessaoDto = usuarioSessaoService.obterUsuario();
				
				rev.setIdConta(usuarioSessaoDto.getIdConta());
				rev.setIdKeyCloak(usuarioSessaoDto.getIdKeycloak());
				rev.setNomeUsuario(usuarioSessaoDto.getNomeCompleto());
				rev.setCpf(usuarioSessaoDto.getCpf());
				
			} catch (ApplicationException e) {
				rev.setNomeUsuario("Anonymous");
			}

		} else {
			rev.setNomeUsuario(USUARIO_PUBLICO);
		}
	}
}
