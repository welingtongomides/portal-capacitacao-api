package br.gov.rj.pcapacitacao.model.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.envers.Audited;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "RL_AVALIACAO_CURSO", schema = "PORTAL_CAPACITACAO")
@Audited
public class AvaliacaoCursoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RL_AVALIACAO_CURSO_id_gen")
    @SequenceGenerator(name = "RL_AVALIACAO_CURSO_id_gen", sequenceName = "SQ_AVALIACAO_CURSO", allocationSize = 1)
    @Column(name = "ID_AVALIACAO_CURSO")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_AVALIACAO")
    private AvaliacaoEntity avaliacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_INSCRICAO_CURSO")
    private InscricaoCursoEntity inscricaoCurso;

    @Column(name = "DT_AVALIACAO")
    private LocalDateTime dataAvaliacao;

    @Column(name = "QT_TENTATIVAS")
    private Integer numeroTentativas;

    @Column(name = "VL_NOTA", precision = 4, scale = 2)
    private BigDecimal valorNota;
}