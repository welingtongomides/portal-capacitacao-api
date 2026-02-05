package br.gov.rj.pcapacitacao.config.auditoria;

import org.hibernate.envers.RevisionListener;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import br.gov.rj.pcapacitacao.model.entity.CustomRevisionEntity;

public class UserRevisionListener implements RevisionListener{

	@Override
    public void newRevision(Object revisionEntity) {
        CustomRevisionEntity rev = (CustomRevisionEntity) revisionEntity;
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        
        if (auth != null && auth.isAuthenticated()) {
            rev.setUsuario(auth.getName());
        } else {
            rev.setUsuario("Anonymous");
        }
    }
}
