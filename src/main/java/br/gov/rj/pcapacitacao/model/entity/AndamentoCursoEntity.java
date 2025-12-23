package br.gov.rj.pcapacitacao.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "RL_ANDAMENTO_CURSO")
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