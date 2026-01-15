package br.gov.rj.pcapacitacao.model.dto.comentario;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ResumoComentarioRespDto {
    private Long totalComentario;
    private BigDecimal notaMedia;
}
