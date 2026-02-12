package br.gov.rj.pcapacitacao.model.entity;

import java.util.Date;

import org.hibernate.envers.RevisionEntity;
import org.hibernate.envers.RevisionNumber;
import org.hibernate.envers.RevisionTimestamp;

import br.gov.rj.pcapacitacao.config.auditoria.UserRevisionListener;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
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
public class CustomRevisionEntity{

	@Id
	@SequenceGenerator(name = "REVINFO_SEQ_GENERATOR", sequenceName = "SQ_REVINFO", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "REVINFO_SEQ_GENERATOR")
	@RevisionNumber
	private Long rev;

	@Column(name = "REVTSTMP")
	@RevisionTimestamp
	private Long timestamp;

	@Transient
	public Date getRevisionDate() {
		return new Date( timestamp );
	}

	@Column(name = "ID_CONTA")
	private Long idConta;
	
	@Column(name = "ID_KEYCLOAK")
	private String idKeyCloak;

	@Column(name = "NR_CPF")
	private String cpf;

	@Column(name = "NM_USUARIO")
	private String nomeUsuario;


}
