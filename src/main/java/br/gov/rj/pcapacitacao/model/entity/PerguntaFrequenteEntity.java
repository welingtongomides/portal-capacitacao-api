package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDateTime;

import org.hibernate.envers.Audited;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "TB_PERGUNTA_FREQUENTE", schema = "PORTAL_CAPACITACAO")
@Audited
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class PerguntaFrequenteEntity {
    @Id
    @SequenceGenerator(name = "PERGUNTA_SEQ_GENERATOR", sequenceName = "SQ_PERGUNTA_FREQUENTE", allocationSize = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PERGUNTA_SEQ_GENERATOR")
    @Column(name = "ID_PERGUNTA_FREQUENTE")
    private Long id;

    @Column(name = "DS_PERGUNTA")
    private String pergunta;

    @Column(name = "DS_RESPOSTA")
    private String resposta;

    @Column(name = "FL_PUBLICADO")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean publicado = false;

    @Column(name = "NR_ORDENACAO")
    private Long ordem;

    @Column(name = "DT_CRIACAO")
    private LocalDateTime dataCriacao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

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
