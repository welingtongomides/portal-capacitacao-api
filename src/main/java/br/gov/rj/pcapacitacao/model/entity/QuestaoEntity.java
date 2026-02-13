package br.gov.rj.pcapacitacao.model.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.envers.Audited;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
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
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_QUESTAO", schema = "PORTAL_CAPACITACAO")
@Audited
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class QuestaoEntity {
    @Id
    @SequenceGenerator(name = "QUESTAO_SEQ_GENERATOR", sequenceName = "SQ_TBQUESTAO", allocationSize = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "QUESTAO_SEQ_GENERATOR")
    @Column(name = "ID_QUESTAO")
    private Long id;

    @Column(name = "DS_QUESTAO")
    private String questao;

    @Column(name = "VL_NOTA", precision = 4, scale = 2)
    private BigDecimal valorNota;

    @Column(name = "FL_RESPOSTA")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean resposta = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_AVALIACAO",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_TBAVALIACAO_TBQUESTAO")
    )
    private AvaliacaoEntity avaliacao;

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
