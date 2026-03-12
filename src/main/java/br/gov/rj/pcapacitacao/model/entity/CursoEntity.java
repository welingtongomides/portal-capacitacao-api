package br.gov.rj.pcapacitacao.model.entity;

import java.sql.Types;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.envers.Audited;

import br.gov.rj.pcapacitacao.model.converter.ModalidadeCursoEnumConverter;
import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import br.gov.rj.pcapacitacao.model.converter.StatusCursoEnumConverter;
import br.gov.rj.pcapacitacao.model.converter.TipoInscricaoCursoEnumConverter;
import br.gov.rj.pcapacitacao.model.enums.ModalidadeCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoInscricaoCursoEnum;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_CURSO", schema = "PORTAL_CAPACITACAO")
@Audited
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class CursoEntity {

    @Id
    @SequenceGenerator(name = "CURSO_SEQ_GENERATOR", sequenceName = "SQ_TBCURSO", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CURSO_SEQ_GENERATOR")
    @Column(name = "ID_CURSO", nullable = false)
    private Long id;

    @Column(name = "ST_CURSO", nullable = false)
    @Convert(converter = StatusCursoEnumConverter.class)
    private StatusCursoEnum statusCurso;

    @Column(name = "NM_TITULO_CURSO", nullable = false, length = 1000)
    private String tituloCurso;

    @Lob
    @JdbcTypeCode(Types.CLOB)
    @Column(name = "DS_CURSO", nullable = false)
    private String descricaoCurso;

    @Column(name = "QT_CARGA_HORARIA", nullable = false)
    private Integer cargaHoraria;

    @Column(name = "QT_PRAZO_CONCLUSAO", nullable = false)
    private Integer prazoConclusao;

    @Column(name = "QT_vagas", nullable = false)
    private Integer quantidadeVagas;

    @Column(name = "IN_TIPO_INSCRICAO", nullable = false)
    @Convert(converter = TipoInscricaoCursoEnumConverter.class)
    private TipoInscricaoCursoEnum tipoInscricao;

    @Column(name = "FL_SUSPENCAO_ABANDONO", nullable = false, length = 1)
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean suspensaoAbandono;

    @Column(name = "IN_MODALIDADE", nullable = false)
    @Convert(converter = ModalidadeCursoEnumConverter.class)
    private ModalidadeCursoEnum modalidade;

    @Column(name = "FL_PUBLICADO", nullable = false, length = 1)
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean publicado;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "ID_ARQUIVO_IMAGEM_CAPA",
            foreignKey = @ForeignKey(name = "FK_TBARQUIVO_TBCURSO"))
    private ArquivoEntity arquivoImagemCapa;

    @Column(name = "QT_PERIODO_CANCELAMENTO")
    private Integer periodoCancelamento;

    @Lob
    @JdbcTypeCode(Types.CLOB)
    @Column(name = "DS_CONTEUDO")
    private String conteudo;

    @Column(name = "DT_CADASTRO", insertable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

    @Column(name = "NR_DIAS_BLOQUEIO_INSCR")
    private Integer numDiasBloqueioInscricao;

    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CursoTipologiaEntity> tipologias;

    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CursoContaEntity> mantenedores;

    @Column(name = "ID_CONTA_CRIADOR")
    private Long idContaCriador;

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

    public List<CursoContaEntity> getMantenedores() {
        if (this.mantenedores == null) {
            this.mantenedores = new ArrayList<>();
        }
        return mantenedores;
    }
}
