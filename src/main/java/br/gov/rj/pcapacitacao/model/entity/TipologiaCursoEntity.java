package br.gov.rj.pcapacitacao.model.entity;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "TB_TIPOLOGIA_CURSO")
public class TipologiaCursoEntity {
    @Id
    @SequenceGenerator(name = "TIPOLOGIA_SEQ_GENERATOR", sequenceName = "SQ_TIPOLOGIA_CURSO", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TIPOLOGIA_SEQ_GENERATOR")

    @Column(name = "ID_TIPOLOGIA_CURSO")
    private Long id;

    @Size(max = 250)
    @NotNull
    @Column(name = "DS_TITULO")
    private String titulo;

    @Size(max = 1000)
    @Column(name = "DS_DESCRICAO")
    private String descricao;

    @Column(name = "FL_PUBLICADO")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean publicado;

    @Column(name = "NR_ORDENACAO")
    private Long ordenacao;

    @Column(name = "DT_CRIACAO")
    private LocalDateTime dataCriacao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

}
