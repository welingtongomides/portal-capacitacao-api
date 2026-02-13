package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDateTime;

import org.hibernate.envers.Audited;

import br.gov.rj.pcapacitacao.model.converter.TipoConteudoAulaEnumConverter;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoAulaEnum;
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
@Table(name = "TB_AULA_CONTEUDO", schema = "PORTAL_CAPACITACAO")
@Audited
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AulaConteudoEntity {

    @Id
    @SequenceGenerator(name = "AULACONTEUDO_SEQ_GENERATOR", sequenceName = "SQ_TBAULACONTEUDO", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "AULACONTEUDO_SEQ_GENERATOR")
    @Column(name = "ID_AULA_CONTEUDO", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_AULA",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_TBAULA_TBAULACONTEUDO")
    )
    private AulaEntity aula;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_ARQUIVO",
            foreignKey = @ForeignKey(name = "FK_TBARQUIVO_TBAULACONTEUDO")
    )
    private ArquivoEntity arquivo;

    @Column(name = "TP_TIPO_CONTEUDO", nullable = false)
    @Convert(converter = TipoConteudoAulaEnumConverter.class)
    private TipoConteudoAulaEnum tipoConteudoAula;

    @Column(name = "DT_CADASTRO", insertable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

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
