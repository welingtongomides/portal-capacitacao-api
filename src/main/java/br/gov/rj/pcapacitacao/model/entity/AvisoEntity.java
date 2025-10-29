package br.gov.rj.pcapacitacao.model.entity;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "TB_AVISO")
public class AvisoEntity {
    @Id
    @SequenceGenerator(name = "AVISO_SEQ_GENERATOR", sequenceName = "SQ_AVISO", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "AVISO_SEQ_GENERATOR")
    @Column(name = "ID_AVISO", nullable = false)
    private Long idAviso;

    @Size(max = 250)
    @NotNull
    @Column(name = "DS_TITULO", nullable = false, length = 250)
    private String dsTitulo;

    @NotNull
    @ColumnDefault("'N'")
    @Column(name = "FL_PUBLICADO", nullable = false)
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean publicado;

    @Column(name = "NR_ORDENACAO")
    private Integer nrOrdenacao;

    @NotNull
    @ColumnDefault("sysdate")
    @Column(name = "DT_CRIACAO", nullable = false)
    private LocalDateTime dtCriacao;

    @ColumnDefault("sysdate")
    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dtAtualizacao;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "aviso")
    private List<AvisoArquivoEntity> arquivos;

    @PrePersist
    public void prePersist() {
        this.dtCriacao = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.dtAtualizacao = LocalDateTime.now();
    }

}
