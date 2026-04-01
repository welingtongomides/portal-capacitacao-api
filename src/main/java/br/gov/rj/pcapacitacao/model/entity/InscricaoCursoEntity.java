package br.gov.rj.pcapacitacao.model.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.envers.Audited;

import br.gov.rj.pcapacitacao.model.converter.MotivoCancelamentoEnumConverter;
import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import br.gov.rj.pcapacitacao.model.converter.StatusAndamentoCursoEnumConverter;
import br.gov.rj.pcapacitacao.model.converter.StatusInscricaoCursoEnumConverter;
import br.gov.rj.pcapacitacao.model.enums.MotivoCancelamentoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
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

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "TB_INSCRICAO_CURSO", schema = "PORTAL_CAPACITACAO")
@Audited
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

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_CONTA_ADM")
    private ContaEntity contaAdm;

    @Column(name = "DT_INSCRICAO")
    private LocalDateTime dataInscricao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

    @Column(name = "DT_CANCELAMENTO")
    private LocalDateTime dtCancelamento;

    @Column(name = "DT_REGISTRO_ABANDONO")
    private LocalDateTime dataRegistroAbandono;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_TURMA")
    private TurmaEntity turma;

    @Column(name = "ST_INSCRICAO")
    @Convert(converter = StatusInscricaoCursoEnumConverter.class)
    private StatusInscricaoCursoEnum statusInscricao;

    @Column(name = "ST_ANDAMENTO")
    @Convert(converter = StatusAndamentoCursoEnumConverter.class)
    private StatusAndamentoCursoEnum statusAndamento;

    @Column(name = "ID_ULTIMO_ANDAMENTO")
    private Long idUltimoAndamento;

    @Column(name = "DT_INICIO")
    private LocalDateTime dataInicio;

    @Column(name = "DT_CONCLUSAO")
    private LocalDateTime dataConclusao;

    @Column(name = "ST_MOTIVO_CANCELAMENTO")
    @Convert(converter = MotivoCancelamentoEnumConverter.class)
    private MotivoCancelamentoEnum motivoCancelamento;

    @Column(name = "NU_INSCRICAO")
    private String numeroInscricao;

    @Column(name = "NR_CONTROLE")
    private String numeroControle;

    @Column(name = "ST_CANCELAMENTO_ADM")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean cancelamentoAdm;

    @Column(name = "VL_NOTA_FINAL", precision = 4, scale = 2)
    private BigDecimal valorNotaFinal;

    @PrePersist
    public void addDataCriacao() {
        this.dataInscricao = LocalDateTime.now();
        this.statusAndamento = StatusAndamentoCursoEnum.NAOINICIADO;
        addDataAtualizacao();
    }

    @PreUpdate
    public void addDataAtualizacao() {
        this.dataAtualizacao = LocalDateTime.now();
    }
}
