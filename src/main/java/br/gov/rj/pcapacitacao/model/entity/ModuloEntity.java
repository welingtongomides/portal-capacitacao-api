package br.gov.rj.pcapacitacao.model.entity;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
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
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TB_MODULO", schema = "PORTAL_CAPACITACAO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloEntity {

    @Id
    @SequenceGenerator(name = "MODULO_SEQ_GENERATOR", sequenceName = "SQ_TBMODULO", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MODULO_SEQ_GENERATOR")
    @Column(name = "ID_MODULO", nullable = false)
    private Long idModulo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_CURSO",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_TBCURSO_TBMODULO") 
    )
    private CursoEntity curso;

    @Column(name = "NM_TITULO", nullable = false, length = 1000)
    private String titulo;

    @Lob
    @Column(name = "DS_MODULO", nullable = false)
    private byte[] descricaoModulo;

    @Column(name = "DS_LOCAL", length = 2000)
    private String local;

    @Lob
    @Column(name = "DS_OUTRAS_INFORMACOES")
    private byte[] outrasInformacoes;

    @Column(name = "FL_PUBLICADO", nullable = false, length = 1)
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean publicado;
    
}