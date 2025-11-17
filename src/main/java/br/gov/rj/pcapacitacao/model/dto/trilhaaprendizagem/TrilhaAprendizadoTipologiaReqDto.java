package br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem;

import br.gov.rj.pcapacitacao.model.dto.CursoTipologiaRespDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaRespDto;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TrilhaAprendizadoTipologiaReqDto {
    private Long id;
    @NotNull
    private TipologiaRespDto tipologia;
    @NotNull
    private String ativo;
}
