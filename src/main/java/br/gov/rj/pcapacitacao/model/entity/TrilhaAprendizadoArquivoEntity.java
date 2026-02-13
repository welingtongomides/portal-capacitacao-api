package br.gov.rj.pcapacitacao.model.entity;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.envers.Audited;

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
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "RL_TRILHAAPRENDIZADO_ARQUIVO")
@Audited
public class TrilhaAprendizadoArquivoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RL_TRILHAAPRENDIZADO_ARQUIVO_id_gen")
    @SequenceGenerator(name = "RL_TRILHAAPRENDIZADO_ARQUIVO_id_gen", sequenceName = "SQ_TRILHAAPRENDIZADO_ARQUIVO", allocationSize = 1)
    @Column(name = "ID_TRILHAAPRENDIZADO_ARQUIVO", nullable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_TRILHA_APRENDIZAGEM", nullable = false)
    private TrilhaAprendizagemEntity trilhaAprendizagem;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_ARQUIVO", nullable = false)
    private ArquivoEntity arquivo;

}
