package br.gov.rj.pcapacitacao.model.entity;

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
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@Setter
@Entity
@Table(name = "TB_FEEDBACK_NOTA")
public class FeedbackNotaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TB_FEEDBACK_NOTA_id_gen")
    @SequenceGenerator(name = "TB_FEEDBACK_NOTA_id_gen", sequenceName = "SQ_FEEDBACK_NOTA", allocationSize = 1)
    @Column(name = "ID_FEEDBACK_NOTA", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "NR_TIPO", nullable = false)
    private Short tipo;

    @NotNull
    @Column(name = "VL_NOTA", nullable = false)
    private Short valorNota;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_FEEDBACK_CURSO", nullable = false)
    private FeedbackCursoEntity feedbackCurso;


}