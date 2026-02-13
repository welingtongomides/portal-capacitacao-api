package br.gov.rj.pcapacitacao.model.entity;

import org.hibernate.envers.Audited;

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
@Table(name = "TB_MODULO_LINKS_CONTEUDO", schema = "PORTAL_CAPACITACAO")
@Audited
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloLinksConteudoEntity {

    @Id
    @SequenceGenerator(name = "MODULOLINKS_SEQ_GENERATOR", sequenceName = "SQ_TBMODULOLINKS", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MODULOLINKS_SEQ_GENERATOR")
    @Column(name = "ID_MODULO_LINKS_CONTEUDO", nullable = false)
    private Long idModuloConteudoLinks;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "ID_MODULO",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_TBMODULO_TBMODULOLINKSCONTEUDO")
    )
    private ModuloEntity modulo;

    @Column(name = "NM_LINK", length = 500)
    private String nomeLink;

    @Column(name = "UR_LINK", nullable = false, length = 4000)
    private String urlLink;
}