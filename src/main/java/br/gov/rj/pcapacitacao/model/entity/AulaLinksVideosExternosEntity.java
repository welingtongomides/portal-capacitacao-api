package br.gov.rj.pcapacitacao.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "TB_AULA_LINKS_VIDEOS_EXTERNOS", schema = "PORTAL_CAPACITACAO")
@Audited
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AulaLinksVideosExternosEntity {

    @Id
    @SequenceGenerator( name = "AULA_LINKS_VIDEOS_EXTERNOS_SEQ_GENERATOR",
                        sequenceName = "SQ_TBAULALINKSVIDEOSEXTERNOS",
                        allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "AULA_LINKS_VIDEOS_EXTERNOS_SEQ_GENERATOR")
    @Column(name = "ID_AULA_LNKS_VDEOS_EXTERN", nullable = false)
    private Long idAulaLinksVideosExternos;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "ID_AULA",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_TBMODULO_TBAULALINKSVIDEOSEXTERNOS")
    )
    private AulaEntity aula;

    @Column(name = "NM_LINK", length = 500)
    private String nomeLink;

    @Column(name = "UR_LINK", nullable = false, length = 4000)
    private String urlLink;
}