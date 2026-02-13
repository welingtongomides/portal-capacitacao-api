package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.envers.Audited;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import br.gov.rj.pcapacitacao.model.converter.TipoStatusPerfilEnumConverter;
import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_CONTA_PERFIL", schema = "PORTAL_CAPACITACAO")
@Audited
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ContaPerfilEntity {

	@Id
	@SequenceGenerator(name = "CONTAPERFIL_SEQ_GENERATOR", sequenceName = "SQ_TBCONTAPERFIL", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CONTAPERFIL_SEQ_GENERATOR")
	@Column(name = "ID_CONTA_PERFIL", nullable = false)
	private Long id;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "ID_CONTA", nullable = false)
	private ContaEntity conta;
	
	@Column(name = "ID_KEYCLOAK")
	private String idKeyCloak;

	@Column(name = "TP_STATUS_PERFIL")
	@Convert(converter = TipoStatusPerfilEnumConverter.class)
	private TipoStatusPerfilEnum status;

	@Column(name = "DT_STATUS")
	@CreationTimestamp
	private LocalDate dataStatus;

	@Column(name = "FL_HABILITADO")
	@Convert(converter = SimNaoBooleanConverter.class)
	private Boolean habilitado;

	@Column(name = "DT_HABILITADO")
	@CreationTimestamp
	private LocalDate dataHabilitado;

	@Column(name = "DS_MOTIVO_REJEICAO")
	private String motivoRejeicao;
	
	@Column(name = "DT_APROVACAO")
	private LocalDate dataAprovacao;

	@Column(name = "DT_REPROVACAO")
	private LocalDate dataReprovacao;
	
	@Column(name = "DT_CADASTRO", updatable = false)
	private LocalDate dataCadastro;
	
    @PrePersist
    public void preInsert() {
    	setDataCadastro(LocalDate.now());
    }

}
