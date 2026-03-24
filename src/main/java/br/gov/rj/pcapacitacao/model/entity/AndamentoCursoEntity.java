package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDate;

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
@Table(name = "RL_ANDAMENTO_CURSO", schema = "PORTAL_CAPACITACAO")
@Audited
public class AndamentoCursoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RL_ANDAMENTO_CURSO_id_gen")
    @SequenceGenerator(name = "RL_ANDAMENTO_CURSO_id_gen", sequenceName = "SQ_ANDAMENTO_CURSO", allocationSize = 1)
    @Column(name = "ID_ANDAMENTO_CURSO")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_INSCRICAO_CURSO")
    private InscricaoCursoEntity inscricaoCurso;

    @Column(name = "DT_ANDAMENTO")
    private LocalDate dataAndamento;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_AULA")
    private AulaEntity aula;


}