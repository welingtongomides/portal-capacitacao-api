package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDateTime;

import org.hibernate.envers.Audited;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_TIPOLOGIA_CURSO", schema = "PORTAL_CAPACITACAO")
@Audited
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class TipologiaTrilhaEntity {
    @Id
    @SequenceGenerator(name = "TIPOLOGIA_SEQ_GENERATOR", sequenceName = "SQ_TIPOLOGIA_CURSO", allocationSize = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TIPOLOGIA_SEQ_GENERATOR")
    @Column(name = "ID_TIPOLOGIA_CURSO")
    private Long id;

    @NotNull
    @Column(name = "DS_TITULO")
    private String titulo;

    @Column(name = "DS_DESCRICAO")
    private String descricao;

    @Column(name = "FL_PUBLICADO")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean publicado;

    @Column(name = "NR_ORDENACAO")
    private Long ordenacao;

    @Column(name = "DT_CRIACAO")
    private LocalDateTime dataCriacao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

    @PrePersist
    public void addDataCriacao() {
        this.dataCriacao = LocalDateTime.now();
        addDataAtualizacao();
    }

    @PreUpdate
    public void addDataAtualizacao() {
        this.dataAtualizacao = LocalDateTime.now();
    }
}
