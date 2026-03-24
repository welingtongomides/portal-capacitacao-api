package br.gov.rj.pcapacitacao.model.entity;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.envers.Audited;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import br.gov.rj.pcapacitacao.model.converter.TipoConteudoEnumConverter;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoEnum;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_QUEMSOMOS_BLOCO", schema = "PORTAL_CAPACITACAO")
@Audited
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BlocoQuemSomosEntity {

	@Id
	@SequenceGenerator(name = "BLOCOQUEMSOMOS_SEQ_GENERATOR", sequenceName = "SQ_TBQUEMSOMOSBLOCO", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "BLOCOQUEMSOMOS_SEQ_GENERATOR")
	@Column(name = "ID_QUEMSOMOS_BLOCO", unique = true, nullable = false, precision = 20)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "ID_QUEMSOMOS", referencedColumnName = "ID_QUEMSOMOS")
	private QuemSomosEntity quemSomos;

	@Column(name = "NM_TITULO", length = 255)
	private String titulo;

	@Column(name = "FL_PUBLICADO", length = 1)
	@Convert(converter = SimNaoBooleanConverter.class)
	private Boolean publicado;

	@Column(name = "FL_EXIBIR_NA_PAGINA", length = 1)
	@Convert(converter = SimNaoBooleanConverter.class)
	private Boolean exibirNaPagina;

	@Lob
	@Column(name = "DS_DESCRICAO")
	private String descricao;

	@Column(name = "TP_TIPO_CONTEUDO", length = 20)
	@Convert(converter = TipoConteudoEnumConverter.class)
	private TipoConteudoEnum tipo;

	@Column(name = "NR_ORDENACAO", precision = 4)
	private Integer ordenacao;

	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinTable(name = "RL_QUEMSOMOS_BLOCO_ARQUIVO",
			schema = "PORTAL_CAPACITACAO",
			joinColumns = @JoinColumn(name = "ID_QUEMSOMOS_BLOCO",
					referencedColumnName = "ID_QUEMSOMOS_BLOCO"),
			inverseJoinColumns = @JoinColumn(name = "ID_ARQUIVO", referencedColumnName = "ID_ARQUIVO"))
	private List<ArquivoEntity> arquivos = new ArrayList<>();

}