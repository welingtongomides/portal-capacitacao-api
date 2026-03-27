package br.gov.rj.pcapacitacao.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "TB_MODULO_LINKS_VIDEOS_EXTERNOS", schema = "PORTAL_CAPACITACAO")
@Audited
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloLinksVideosExternosEntity {

    @Id
    @SequenceGenerator( name = "MODULO_LINKS_VIDEOS_EXTERNOS_SEQ_GENERATOR",
                        sequenceName = "SQ_TBMODULOLINKSVIDEOSEXTERNOS",
                        allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MODULO_LINKS_VIDEOS_EXTERNOS_SEQ_GENERATOR")
    @Column(name = "ID_MODULO_LNKS_VDEOS_EXTERN", nullable = false)
    private Long idModuloLinksVideosExternos;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "ID_MODULO",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_TBMODULO_TBMODULOLINKSVIDEOSEXTERNOS")
    )
    private ModuloEntity modulo;

    @Column(name = "NM_LINK", length = 500)
    private String nomeLink;

    @Column(name = "UR_LINK", nullable = false, length = 4000)
    private String urlLink;
}