package br.gov.rj.pcapacitacao.model.dto;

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
public class AvisoDto {
    private Long id;
    @NotNull
    private String dsTitulo;
    @NotNull
    private String flPublicado;
    private Integer nrOrdenacao;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;
    private List<AvisoArquivoDto> arquivos;
    private Boolean publicado = Boolean.FALSE;
}
