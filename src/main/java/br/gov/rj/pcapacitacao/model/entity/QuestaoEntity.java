package br.gov.rj.pcapacitacao.model.entity;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "TB_QUESTAO")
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

    @Column(name = "NM_TITULO")
    private String titulo;

    @Column(name = "VL_NOTA")
    private Long valorNota;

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
