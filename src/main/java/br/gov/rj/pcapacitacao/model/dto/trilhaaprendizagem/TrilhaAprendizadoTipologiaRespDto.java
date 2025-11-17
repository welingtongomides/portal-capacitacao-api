package br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem;

import br.gov.rj.pcapacitacao.model.dto.curso.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.CursoTipologiaRespDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaRespDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TrilhaAprendizadoTipologiaRespDto {
    private Long id;
    private TipologiaRespDto tipologia;
    private List<CursoTipologiaRespDto> cursos;
}
