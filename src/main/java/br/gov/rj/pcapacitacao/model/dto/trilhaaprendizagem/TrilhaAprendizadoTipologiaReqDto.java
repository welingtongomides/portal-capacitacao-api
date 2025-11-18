package br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem;

import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaReqDto;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TrilhaAprendizadoTipologiaReqDto {
    private Long id;
    @NotNull
    private Long idTipologia;
    @NotNull
    private String ativo;
}
