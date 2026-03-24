package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDateTime;

import org.hibernate.envers.Audited;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_PARAMETRO", schema = "PORTAL_CAPACITACAO")
@Audited 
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
    
    @Column(name = "VR_PARAMETRO_PADRAO", length = 255, nullable = false)
    private String valorPadrao;
    
    @Column(name = "DT_ATUALIZACAO", nullable = false)
    private LocalDateTime dataAtualizacao;

    @Column(name = "NM_USUARIO_ATUALIZACAO", length = 100)
    private String usuario;

    @PrePersist
    @PreUpdate
    public void preUpdate() {
        this.dataAtualizacao = LocalDateTime.now();
    }
    
}