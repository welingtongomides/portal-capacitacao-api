package br.gov.rj.pcapacitacao.model.entity;

import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.JdbcTypeCode;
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
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TB_AULA", schema = "PORTAL_CAPACITACAO")
@Audited
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AulaEntity {

    @Id
    @SequenceGenerator(name = "AULA_SEQ_GENERATOR", sequenceName = "SQ_TBAULA", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "AULA_SEQ_GENERATOR")
    @Column(name = "ID_AULA", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_MODULO",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_TBMODULO_TBAULA")
    )
    private ModuloEntity modulo;

    @Column(name = "NM_TITULO")
    private String titulo;

    @Column(name = "DS_HORARIO_INICIO")
    private String horarioInicio;

    @Column(name = "DS_HORARIO_FIM")
    private String horarioFim;

    @Column(name = "DT_INICIO_AULA")
    private LocalDate dataInicio;

    @Lob
    @JdbcTypeCode(Types.CLOB)
    @Column(name = "DS_AULA")
    private String descricao;

    @Column(name = "FL_PUBLICADO")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean publicado;

    @OneToMany(mappedBy = "aula", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AulaConteudoEntity> conteudos;

    @OneToMany(mappedBy = "modulo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AulaLinksVideosExternosEntity> linksVideosExterno;

    @Column(name = "NR_ORDENACAO")
    private Integer ordenacao;

    @Column(name = "DT_CADASTRO", insertable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

    @PrePersist
    public void addDataCriacao() {
        if (this.dataCriacao == null) {
            this.dataCriacao = LocalDateTime.now();
        }
    }

    @PreUpdate
    public void addDataAtualizacao() {
        if (this.dataAtualizacao == null) {
            this.dataAtualizacao = LocalDateTime.now();
        }
    }
    
}