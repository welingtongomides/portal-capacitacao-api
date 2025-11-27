package br.gov.rj.pcapacitacao.model.entity;

import br.gov.rj.pcapacitacao.model.converter.StatusAndamentoCursoEnumConverter;
import br.gov.rj.pcapacitacao.model.converter.StatusInscricaoCursoEnumConverter;
import br.gov.rj.pcapacitacao.model.enums.StatusInscricaoCursoEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "TB_INSCRICAO_CURSO")
public class InscricaoCursoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TB_INSCRICAO_CURSO_id_gen")
    @SequenceGenerator(name = "TB_INSCRICAO_CURSO_id_gen", sequenceName = "SQ_INSCRICAO_CURSO", allocationSize = 1)
    @Column(name = "ID_INSCRICAO_CURSO")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_CONTA")
    private ContaEntity conta;

    @Column(name = "DT_INSCRICAO")
    private LocalDateTime dataInscricao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

    @Column(name = "DT_CANCELAMENTO")
    private LocalDateTime dtCancelamento;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_TURMA")
    private TurmaEntity turma;

    @Column(name = "ST_INSCRICAO")
    @Convert(converter = StatusInscricaoCursoEnumConverter.class)
    private StatusInscricaoCursoEnum statusInscricao;

    @Column(name = "ST_ANDAMENTO")
    @Convert(converter = StatusAndamentoCursoEnumConverter.class)
    private StatusInscricaoCursoEnum statusAndamento;

    @Column(name = "DT_INICIO")
    private LocalDateTime dataInicio;

    @ColumnDefault("sysdate")
    @Column(name = "DT_ULTIMO_ANDAMENTO")
    private LocalDateTime dataUltimoAndamento;

    @PrePersist
    public void addDataCriacao() {
        this.dataInscricao = LocalDateTime.now();
        this.statusAndamento = StatusInscricaoCursoEnum.PENDENTE;
        addDataAtualizacao();
    }

    @PreUpdate
    public void addDataAtualizacao() {
        this.dataAtualizacao = LocalDateTime.now();
    }

}
