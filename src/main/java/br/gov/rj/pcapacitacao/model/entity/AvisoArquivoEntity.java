package br.gov.rj.pcapacitacao.model.entity;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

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
@Table(name = "RL_AVISO_ARQUIVO")
public class AvisoArquivoEntity {
    @Id
    @SequenceGenerator(name = "AVISO_ARQUIVO_SEQ_GENERATOR", sequenceName = "SQ_AVISO_ARQUIVO", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "AVISO_ARQUIVO_SEQ_GENERATOR")
    @Column(name = "ID_AVISO_ARQUIVO", nullable = false)
    private Long idAvisoArquivo;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_AVISO", nullable = false)
    private AvisoEntity aviso;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "ID_ARQUIVO", nullable = false)
    private ArquivoEntity arquivo;

}
