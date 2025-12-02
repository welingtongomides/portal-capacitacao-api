package br.gov.rj.pcapacitacao.model.entity;

import br.gov.rj.pcapacitacao.model.converter.TipoConteudoModuloEnumConverter;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoModuloEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "TB_MODULO_CONTEUDO", schema = "PORTAL_CAPACITACAO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloConteudoEntity {

    @Id
    @SequenceGenerator(name = "MODULOCONTEUDO_SEQ_GENERATOR", sequenceName = "SQ_TBMODULOCONTEUDO", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MODULOCONTEUDO_SEQ_GENERATOR")
    @Column(name = "ID_MODULO_CONTEUDO", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_MODULO",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_TBMODULO_TBMODULOCONTEUDO")
    )
    private ModuloEntity modulo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_ARQUIVO",
            foreignKey = @ForeignKey(name = "FK_TBARQUIVO_TBMODULOCONTEUDO")
    )
    private ArquivoEntity arquivo;

    @Column(name = "TP_TIPO_CONTEUDO", nullable = false)
    @Convert(converter = TipoConteudoModuloEnumConverter.class)
    private TipoConteudoModuloEnum tipoConteudoModulo;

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
