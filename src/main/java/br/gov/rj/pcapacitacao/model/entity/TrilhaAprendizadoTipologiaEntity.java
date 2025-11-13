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
@Table(name = "RL_TRILHA_APRENDIZ_TIPOLOGIA")
public class TrilhaAprendizadoTipologiaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RL_TRILHA_APRENDIZ_TIPOLOGIA_id_gen")
    @SequenceGenerator(name = "RL_TRILHA_APRENDIZ_TIPOLOGIA_id_gen", sequenceName = "SQ_TRILHA_APRENDIZ_TIPOLOGIA", allocationSize = 1)
    @Column(name = "TRILHA_APRENDIZ_TIPOLOGIA", nullable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_TRILHA_APRENDIZAGEM", nullable = false)
    private TrilhaAprendizagemEntity trilhaAprendizagemEntity;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_TIPOLOGIA_CURSO", nullable = false)
    private TipologiaCursoEntity tipologiaCurso;

}
