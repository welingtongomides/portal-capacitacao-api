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
@Table(name = "RL_CONTA_CURSO_FAVORITO", schema = "PORTAL_CAPACITACAO")
@Audited
public class ContaCursoFavoritoEntity {
	@Id
    @SequenceGenerator(name = "CONTACURSOFAVORITO_SEQ_GENERATOR", sequenceName = "SQ_RLCONTACURSOFAVORITO", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CONTACURSOFAVORITO_SEQ_GENERATOR")
    @Column(name = "ID_CONTA_CURSO_FAVORITO", nullable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_CONTA", nullable = false)
    private ContaEntity conta;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_CURSO", nullable = false)
    private CursoEntity curso;

}
