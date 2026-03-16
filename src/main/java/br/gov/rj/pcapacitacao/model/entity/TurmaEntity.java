package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.envers.Audited;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import br.gov.rj.pcapacitacao.model.converter.StatusTurmaEnumConverter;
import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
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
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TB_TURMA", schema = "PORTAL_CAPACITACAO")
@Audited
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TurmaEntity {

	@Id
	@SequenceGenerator(name = "TURMA_SEQ_GENERATOR", sequenceName = "SQ_TBTURMA", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TURMA_SEQ_GENERATOR")
    @Column(name = "ID_TURMA", nullable = false)
    private Long idTurma;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_CURSO",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_TBCURSO_TBTURMA")
    )
    private CursoEntity curso;

    @Column(name = "DT_INICIO_TURMA", nullable = false)
    private LocalDate dataInicioTurma;

    @Column(name = "DT_FIM_TURMA")
    private LocalDate dataFimTurma;

    @Column(name = "DS_LOCAL", nullable = false, length = 2000)
    private String local;

    @Column(name = "FL_INDETERMINADO", nullable = false, length = 1)
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean indeterminado;

    @Column(name = "FL_ILIMITADA")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean ilimitada;

    @Column(name = "ST_INSCRICAO_TURMA", nullable = false)
    @Convert(converter = StatusTurmaEnumConverter.class)
    private StatusTurmaEnum statusInscricaoTurma;

    @Column(name = "DT_CADASTRO", insertable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

    @Column(name = "QT_VAGAS", nullable = false)
    private Integer quantidadeVagas;

    @PrePersist
    public void addDataCriacao() {
        if (this.dataCriacao == null) {
            this.dataCriacao = LocalDateTime.now();
        }
    }

    @PreUpdate
    public void addDataAtualizacao() {
        if (this.dataAtualizacao == null) {
            this.dataAtualizacao = LocalDateTime.now();
        }
    }
}
