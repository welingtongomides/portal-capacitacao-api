package br.gov.rj.pcapacitacao.model.entity;

import org.hibernate.envers.DefaultRevisionEntity;
import org.hibernate.envers.RevisionEntity;

import br.gov.rj.pcapacitacao.config.auditoria.UserRevisionListener;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "REVINFO", schema = "PORTAL_CAPACITACAO")
@RevisionEntity(UserRevisionListener.class)
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class CustomRevisionEntity extends DefaultRevisionEntity{

	private static final long serialVersionUID = 1L;

	@Column(name = "USUARIO")
    private String usuario;

}
