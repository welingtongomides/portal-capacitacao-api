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
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "TB_PERGUNTA_FREQUENTE")
public class PerguntaFrequenteEntity {
    @Id
    @SequenceGenerator(name = "PERGUNTA_SEQ_GENERATOR", sequenceName = "SQ_PERGUNTA_FREQUENTE", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PERGUNTA_SEQ_GENERATOR")
    @Column(name = "ID_PERGUNTA_FREQUENTE", nullable = false)
    private Long idPerguntaFrequente;

    @Size(max = 250)
    @Column(name = "DS_PERGUNTA", nullable = false, length = 250)
    private String dsPergunta;

    @Size(max = 1000)
    @Column(name = "DS_RESPOSTA", nullable = false, length = 1000)
    private String dsResposta;

    @Column(name = "FL_PUBLICADO", nullable = false)
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean publicado = false;

    @Column(name = "NR_ORDENACAO", nullable = false)
    private Long nrOrdenacao;


    @Column(name = "DT_CRIACAO", nullable = false)
    private LocalDateTime dtCriacao;

    @Column(name = "DT_ATUALIZACAO", nullable = false)
    private LocalDateTime dtAtualizacao;

}
