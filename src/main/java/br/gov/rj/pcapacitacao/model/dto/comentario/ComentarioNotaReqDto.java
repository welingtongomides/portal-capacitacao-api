package br.gov.rj.pcapacitacao.model.dto.comentario;

import br.gov.rj.pcapacitacao.model.enums.TipoNotaAvaliacaoEnum;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ComentarioNotaReqDto {
    @NotNull
    private Integer codigo;
    @NotNull
    private Integer valorNota;
}
