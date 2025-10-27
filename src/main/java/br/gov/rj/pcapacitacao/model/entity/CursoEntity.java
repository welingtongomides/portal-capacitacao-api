package br.gov.rj.pcapacitacao.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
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
    private Long idCurso;

    @Column(name = "ST_CURSO", nullable = false)
    private Integer statusCurso;

    @Column(name = "NM_TITULO_CURSO", nullable = false, length = 1000)
    private String tituloCurso;

    @Lob
    @Column(name = "DS_CURSO", nullable = false)
    private byte[] descricaoCurso;

    @Column(name = "QT_CARGA_HORARIA", nullable = false)
    private Integer cargaHoraria;

    @Column(name = "QT_PRAZO_CONCLUSAO", nullable = false)
    private Integer prazoConclusao;

    @Column(name = "IN_TIPO_INSCRICAO", nullable = false)
    private Integer tipoInscricao;

    @Column(name = "FL_SUSPENCAO_ABANDONO", nullable = false, length = 1)
    private String suspensaoAbandono;

    @Column(name = "IN_MODALIDADE", nullable = false)
    private Integer modalidade;

    @Column(name = "FL_PUBLICADO", nullable = false, length = 1)
    private String publicado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_ARQUIVO_IMAGEM_CAPA", foreignKey = @ForeignKey(name = "FK_TBARQUIVO_TBCURSO"))
    private ArquivoEntity arquivoImagemCapa;

    @Column(name = "QT_PERIODO_CANCELAMENTO")
    private Integer periodoCancelamento;

    @Lob
    @Column(name = "DS_CONTEUDO", nullable = false)
    private byte[] conteudo;
}
