package br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoReqDto;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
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
public class TrilhaAprendizagemReqDto {
    private Long id;
    @NotNull
    private String titulo;
    @NotNull
    private String descricao;
    @NotNull
    private Boolean publicado;
    @NotNull
    private Long ordenacao;
    @NotNull
    private Long idImagem;
    private Long idImagemExcluida;
    private List<TrilhaAprendizadoArquivoReqDto> arquivos;
    private List<TrilhaAprendizadoTipologiaReqDto> tipologias;
}
