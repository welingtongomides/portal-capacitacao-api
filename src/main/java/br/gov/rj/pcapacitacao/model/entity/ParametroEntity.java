package br.gov.rj.pcapacitacao.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_PARAMETRO", schema = "PORTAL_CAPACITACAO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ParametroEntity {

    @Id
    @Column(name = "SG_PARAMETRO", length = 20, nullable = false)
    private String sigla;

    @Column(name = "DS_PARAMETRO", length = 100, nullable = false)
    private String descricao;

    @Column(name = "VR_PARAMETRO", length = 255, nullable = false)
    private String valor;
    
}