package br.gov.rj.pcapacitacao.model.dto.comentario;

import br.gov.rj.pcapacitacao.model.enums.TipoNotaAvaliacaoEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ComentarioNotaRespDto {
    private Long id;
    private TipoNotaAvaliacaoEnum tipo;
    private Integer valorNota;
}
