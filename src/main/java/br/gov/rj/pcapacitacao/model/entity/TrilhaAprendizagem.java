package br.gov.rj.pcapacitacao.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "TB_TRILHA_APRENDIZAGEM")
public class TrilhaAprendizagem {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TB_TRILHA_APRENDIZAGEM_id_gen")
    @SequenceGenerator(name = "TB_TRILHA_APRENDIZAGEM_id_gen", sequenceName = "SQ_TRILHA_APRENDIZAGEM", allocationSize = 1)
    @Column(name = "ID_TRILHA_APRENDIZAGEM")
    private Long id;

    @Column(name = "DS_TITULO")
    private String titulo;

    @Column(name = "DS_DESCRICAO")
    private String descricao;

    @Column(name = "FL_PUBLICADO")
    private Boolean publicado;

    @Column(name = "NR_ORDENACAO")
    private Long ordenacao;

    @Column(name = "DT_CRIACAO")
    private LocalDateTime dataCriacao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_ARQUIVO")
    private ArquivoEntity arquivo;

}
