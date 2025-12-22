package br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem;

import java.util.List;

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
public class TrilhaAprendizagemReqDto {
    private Long id;
    @NotNull
    private String titulo;
    @NotNull
    private String tituloCard;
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
    @NotEmpty(message = "Ao menos uma tipologia deve ser informada.")
    private List<TrilhaAprendizadoTipologiaReqDto> tipologias;
}
