package br.gov.rj.pcapacitacao.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
    private Long idModuloConteudo;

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

    @Column(name = "FL_TIPO_CONTEUDO", nullable = false)
    private Integer tipoConteudo;  
    // 1 - Conteúdo, 2 - Imagem, 3 - Material de apoio, 4 - Link

    @Column(name = "NM_LINK_MODULO_CONTEUDO", length = 500)
    private String nomeLink;

    @Column(name = "UR_MODULO_CONTEUDO", length = 4000)
    private String urlConteudo;
    
}
