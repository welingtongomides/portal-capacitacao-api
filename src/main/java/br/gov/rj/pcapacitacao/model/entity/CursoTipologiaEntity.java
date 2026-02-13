package br.gov.rj.pcapacitacao.model.entity;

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
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "RL_CURSO_TIPOLOGIA", schema = "PORTAL_CAPACITACAO")
@Audited
public class CursoTipologiaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RL_CURSO_TIPOLOGIA_id_gen")
    @SequenceGenerator(name = "RL_CURSO_TIPOLOGIA_id_gen", sequenceName = "SQ_CURSO_TIPOLOGIA", allocationSize = 1)
    @Column(name = "ID_CURSO_TIPOLOGIA", nullable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_TIPOLOGIA_CURSO", nullable = false)
    private TipologiaTrilhaEntity tipologia;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ID_CURSO", nullable = false)
    private CursoEntity curso;

}
