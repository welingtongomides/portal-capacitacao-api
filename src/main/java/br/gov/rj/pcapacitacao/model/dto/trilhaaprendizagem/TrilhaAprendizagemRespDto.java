package br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem;

import java.util.List;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TrilhaAprendizagemRespDto {
    private Long id;
    private String titulo;
    private String tituloCard;
    private String descricao;
    private Boolean publicado;
    private Long ordenacao;
    private ArquivoRespDto imagem;
    private List<TrilhaAprendizadoArquivoRespDto> arquivos;
    private List<TrilhaAprendizadoTipologiaRespDto> tipologias;
}
