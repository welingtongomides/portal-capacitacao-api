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
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "TB_FEEDBACK_CURSO")
public class FeedbackCursoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TB_FEEDBACK_CURSO_id_gen")
    @SequenceGenerator(name = "TB_FEEDBACK_CURSO_id_gen", sequenceName = "SQ_FEEDBACK_CURSO", allocationSize = 1)
    @Column(name = "ID_FEEDBACK_CURSO", nullable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_INSCRICAO_CURSO", nullable = false)
    private InscricaoCursoEntity inscricaoCurso;

    @NotNull
    @Column(name = "DT_AVALIACAO", nullable = false)
    private LocalDate dataAvaliacao;

    @Size(max = 1000)
    @Column(name = "DS_AVALIACAO", length = 1000)
    private String descricao;


}