package br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TrilhaAprendizagemRespDto {
    private Long id;
    private String titulo;
    private String descricao;
    private String cursos;
    private Boolean publicado;
    private Long ordenacao;
    private TrilhaAprendizadoArquivoReqDto imagem;
    private List<TrilhaAprendizadoArquivoReqDto> arquivos;
    private List<TrilhaAprendizadoTipologiaRespDto> tipologias;
}
