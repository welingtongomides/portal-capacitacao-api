package br.gov.rj.pcapacitacao.model.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AvisoDto {
    private Long idAviso;
    private String dsTitulo;
    private Integer nrOrdenacao;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;
    private List<AvisoArquivoDto> arquivos;
    private Boolean publicado = Boolean.FALSE;
}
