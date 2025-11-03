package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDate;
import java.util.List;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_QUEMSOMOS", schema = "PORTAL_CAPACITACAO")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class QuemSomosEntity {

	@Id
	@SequenceGenerator(name = "QUEMSOMOS_SEQ_GENERATOR", sequenceName = "SQ_TBQUEMSOMOS", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "QUEMSOMOS_SEQ_GENERATOR")
	@Column(name = "ID_QUEMSOMOS", unique = true, nullable = false, precision = 20)
	private Long id;

	@Column(name = "ST_PUBLICADO", length = 1)
	@Convert(converter = SimNaoBooleanConverter.class)
	private Boolean publicado;

	@Column(name = "NR_ORDENACAO")
	private Integer ordenacao;

	@Column(name = "DT_CRIACAO", insertable = false, updatable = false)
	private LocalDate dataCriacao;

	@Column(name = "DT_ATUALIZACAO")
	private LocalDate dataAtualizacao;
	
	@OneToMany(mappedBy = "quemSomos", targetEntity = BlocoQuemSomosEntity.class, cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
	private List<BlocoQuemSomosEntity> blocos;


}