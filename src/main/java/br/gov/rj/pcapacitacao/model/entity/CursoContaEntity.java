package br.gov.rj.pcapacitacao.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "RL_CURSO_CONTA")
public class CursoContaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_RL_CURSO_CONTA")
    @SequenceGenerator(name = "SEQ_RL_CURSO_CONTA", sequenceName = "sq_curso_conta", allocationSize = 1)
    @Column(name = "ID_CURSO_CONTA", nullable = false)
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

    @Column(name = "DT_CADASTRO", insertable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @PrePersist
    public void addDataCriacao() {
        if (this.dataCriacao == null) {
            this.dataCriacao = LocalDateTime.now();
        }
    }

}
