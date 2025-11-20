package br.gov.rj.pcapacitacao.model.dto.tipologia;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TipologiaReqDto {
    private Long id;
    @NotBlank
    @Size(max = 250)
    private String titulo;
    @NotBlank
    @Size(max = 1000)
    private String descricao;
    @NotNull
    private Boolean publicado;
    @NotNull
    private Long ordenacao;
}
