package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.envers.Audited;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_TRILHA_APRENDIZAGEM", schema = "PORTAL_CAPACITACAO")
@Audited
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class TrilhaAprendizagemEntity {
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
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean publicado;

    @Column(name = "NR_ORDENACAO")
    private Long ordenacao;

    @Column(name = "DT_CRIACAO")
    private LocalDateTime dataCriacao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_ARQUIVO")
    private ArquivoEntity imagem;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "trilhaAprendizagem")
    private List<TrilhaAprendizadoArquivoEntity> arquivos;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "trilhaAprendizagem")
    private List<TrilhaAprendizadoTipologiaEntity> tipologias;

    @PrePersist
    public void addDataCriacao() {
        this.dataCriacao = LocalDateTime.now();
        addDataAtualizacao();
    }

    @PreUpdate
    public void addDataAtualizacao() {
        this.dataAtualizacao = LocalDateTime.now();
    }
}
