package br.gov.rj.pcapacitacao.model.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "RL_AVALIACAO_CURSO")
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

    @Column(name = "FL_APROVADO")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean aprovado = false;


}