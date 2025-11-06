package br.gov.rj.pcapacitacao.model.dto.aviso;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AvisoReqDto {
    private Long id;
    @NotNull
    @NotBlank
    private String titulo;
    @NotNull
    private Long ordem;
    private List<AvisoArquivoReqDto> arquivos;
    @NotNull
    private Boolean publicado = Boolean.FALSE;
}
