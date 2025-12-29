package br.gov.rj.pcapacitacao.model.entity;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "TB_AVALIACAO")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class AvaliacaoEntity {
    @Id
    @SequenceGenerator(name = "AVALIACAO_SEQ_GENERATOR", sequenceName = "SQ_TBAVALIACAO", allocationSize = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "AVALIACAO_SEQ_GENERATOR")
    @Column(name = "ID_AVALIACAO")
    private Long id;

    @Column(name = "NM_AVALIACAO")
    private String nome;

    @Column(name = "QT_TENTATIVAS")
    private Integer numeroTentativas;

    @Column(name = "QT_TEMPO_FINALIZAR")
    private Integer quantidadeTempoFinalizarAvaliacao;

    @Column(name = "FL_PUBLICADO")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean publicado = false;

    @Column(name = "FL_RANDOMIZAR_QUESTOES")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean randomizarQuestoes = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_MODULO",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_TBMODULO_TBAVALIACAO")
    )
    private ModuloEntity modulo;

    @OneToMany(mappedBy = "avaliacao", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuestaoEntity> questoes;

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
