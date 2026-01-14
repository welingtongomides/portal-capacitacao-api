package br.gov.rj.pcapacitacao.model.dto.comentario;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TotalComentarioRespDto {
    private Long total;
    private ComentarioRespDto comentario;
}
