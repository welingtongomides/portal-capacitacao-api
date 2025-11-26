package br.gov.rj.pcapacitacao.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@Setter
@Entity
@Table(name = "RL_CURSO_TIPOLOGIA")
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
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_CURSO", nullable = false)
    private CursoEntity curso;

}
