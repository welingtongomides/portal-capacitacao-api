package br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoReqDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TrilhaAprendizadoArquivoRespDto {
    private Long id;
    private ArquivoReqDto arquivo;
}
