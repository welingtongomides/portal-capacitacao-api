package br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem;

import java.util.List;

import br.gov.rj.pcapacitacao.model.dto.curso.CursoTipologiaRespDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaRespDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TrilhaAprendizadoTipologiaRespDto {
    private Long id;
    private TipologiaRespDto tipologia;
    private List<CursoTipologiaRespDto> cursos;
}
