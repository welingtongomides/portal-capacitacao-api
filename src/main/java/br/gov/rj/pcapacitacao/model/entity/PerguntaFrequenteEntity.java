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
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "TB_PERGUNTA_FREQUENTE")
public class PerguntaFrequenteEntity {
    @Id
    @SequenceGenerator(name = "PERGUNTA_SEQ_GENERATOR", sequenceName = "SQ_PERGUNTA_FREQUENTE", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PERGUNTA_SEQ_GENERATOR")
    @Column(name = "ID_PERGUNTA_FREQUENTE")
    private Long idPerguntaFrequente;

    @Column(name = "DS_PERGUNTA")
    private String dsPergunta;

    @Column(name = "DS_RESPOSTA")
    private String dsResposta;

    @Column(name = "FL_PUBLICADO")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean publicado = false;

    @Column(name = "NR_ORDENACAO")
    private Long nrOrdenacao;


    @Column(name = "DT_CRIACAO")
    private LocalDateTime dtCriacao;

    @Column(name = "DT_ATUALIZACAO")
    private LocalDateTime dtAtualizacao;

}
