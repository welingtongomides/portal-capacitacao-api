package br.gov.rj.pcapacitacao.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "RL_AVALIACAO_QUESTAO")
public class AvaliacaoQuestaoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RL_AVALIACAO_QUESTAO_id_gen")
    @SequenceGenerator(name = "RL_AVALIACAO_QUESTAO_id_gen", sequenceName = "SQ_AVALIACAO_QUESTAO", allocationSize = 1)
    @Column(name = "ID_AVALIACAO_QUESTAO")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_AVALIACAO_CURSO")
    private AvaliacaoCursoEntity avaliacaoCurso;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_QUESTAO")
    private QuestaoEntity questao;

    @Column(name = "VL_NOTA", precision = 4, scale = 2)
    private BigDecimal valorNota;


}