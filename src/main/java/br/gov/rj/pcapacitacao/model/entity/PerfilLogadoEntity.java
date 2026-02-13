package br.gov.rj.pcapacitacao.model.entity;

import org.hibernate.envers.Audited;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_PERFIL_LOGADO", schema = "PORTAL_CAPACITACAO")
@Audited
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class PerfilLogadoEntity {

	@Id
	@Column(name = "ID_CONTA")
	private Long idConta;
	
	@Column(name = "ID_PERFIL_KEYCLOAK")
	private String idPefil;


}
