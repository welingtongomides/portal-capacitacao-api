package br.gov.rj.pcapacitacao.model.entity;

import br.gov.rj.pcapacitacao.model.converter.StatusAndamentoCursoEnumConverter;
import br.gov.rj.pcapacitacao.model.converter.TipoNotaAvaliacaoEnumConverter;
import br.gov.rj.pcapacitacao.model.enums.TipoNotaAvaliacaoEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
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
    @Column(name = "ID_FEEDBACK_NOTA")
    private Long id;

    @Column(name = "NR_TIPO")
    @Convert(converter = TipoNotaAvaliacaoEnumConverter.class)
    private TipoNotaAvaliacaoEnum tipo;

    @Column(name = "VL_NOTA")
    private Integer valorNota;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_FEEDBACK_CURSO")
    private FeedbackCursoEntity feedbackCurso;


}