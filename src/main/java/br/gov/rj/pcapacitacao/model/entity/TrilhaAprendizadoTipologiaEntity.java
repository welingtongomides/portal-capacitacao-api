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
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "RL_TRILHA_APRENDIZ_TIPOLOGIA", schema = "PORTAL_CAPACITACAO")
@Audited
public class TrilhaAprendizadoTipologiaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RL_TRILHA_APRENDIZ_TIPOLOGIA_id_gen")
    @SequenceGenerator(name = "RL_TRILHA_APRENDIZ_TIPOLOGIA_id_gen", sequenceName = "SQ_TRILHA_APRENDIZ_TIPOLOGIA", allocationSize = 1)
    @Column(name = "ID_TRILHA_APRENDIZ_TIPOLOGIA")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_TRILHA_APRENDIZAGEM")
    private TrilhaAprendizagemEntity trilhaAprendizagem;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_TIPOLOGIA_CURSO")
    private TipologiaTrilhaEntity tipologia;

}
