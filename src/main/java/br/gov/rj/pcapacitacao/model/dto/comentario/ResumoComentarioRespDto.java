package br.gov.rj.pcapacitacao.model.dto.comentario;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ResumoComentarioRespDto {
    private Long totalComentario;
    private BigDecimal notaMedia;
}
