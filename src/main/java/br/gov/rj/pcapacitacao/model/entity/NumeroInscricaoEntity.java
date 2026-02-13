package br.gov.rj.pcapacitacao.model.entity;

import org.hibernate.envers.Audited;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "TB_NUMERO_INSCRICAO", schema = "PORTAL_CAPACITACAO")
@Audited
public class NumeroInscricaoEntity {
    @Id
    @Size(max = 4)
    @Column(name = "NU_ANO", nullable = false, length = 4)
    private String nuAno;

    @NotNull
    @Column(name = "NU_INSCRICAO", nullable = false)
    private Long nuInscricao;

}