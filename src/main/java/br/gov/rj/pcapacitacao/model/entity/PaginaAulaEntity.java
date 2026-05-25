package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.envers.Audited;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OrderBy;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_PAGINA_AULA", schema = "GESCAP")
@Audited
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PaginaAulaEntity {

    @Id
    @SequenceGenerator(name = "PAGINA_AULA_SEQ_GENERATOR", sequenceName = "SQ_TBPAGINAAULA", allocationSize = 1, initialValue = 1, schema = "GESCAP")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PAGINA_AULA_SEQ_GENERATOR")
    @Column(name = "ID_PAGINA_AULA", unique = true, nullable = false, precision = 20)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "ID_AULA",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_TBAULA_TBPAGINAAULA")
    )
    private AulaEntity aula;

    @Column(name = "NM_TITULO", nullable = false)
    private String titulo;

    @Column(name = "DS_DESCRICAO")
    private String descricao;

    @Column(name = "FL_PUBLICADO", length = 1)
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean publicado;

    @Column(name = "FL_APRESENTAR_NO_MENU", length = 1)
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean apresentarNoMenu;

    @Column(name = "NR_ORDENACAO")
    private Integer ordenacao;

    @Column(name = "DT_CRIACAO", insertable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

    @OneToMany(mappedBy = "paginaAula", targetEntity = BlocoPaginaAulaEntity.class, cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @OrderBy("ordenacao ASC")
    private List<BlocoPaginaAulaEntity> blocos;
}
