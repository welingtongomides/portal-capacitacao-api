package br.gov.rj.pcapacitacao.model.entity;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "TB_ALTERNATIVA")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class AlternativaEntity {
    @Id
    @SequenceGenerator(name = "ALTERNATIVA_SEQ_GENERATOR", sequenceName = "SQ_TBALTERNATIVA", allocationSize = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ALTERNATIVA_SEQ_GENERATOR")
    @Column(name = "ID_ALTERNATIVA")
    private Long id;

    @Column(name = "DS_ALTERNATIVA")
    private String descricao;

    @Column(name = "FL_CORRETA")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean correta = false;

    @Column(name = "DT_CRIACAO")
    private LocalDateTime dataCriacao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_QUESTAO",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_TBQUESTAO_TBALTERNATIVA")
    )
    private QuestaoEntity questao;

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
