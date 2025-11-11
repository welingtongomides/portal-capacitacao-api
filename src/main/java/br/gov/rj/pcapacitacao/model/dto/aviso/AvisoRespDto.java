package br.gov.rj.pcapacitacao.model.dto.aviso;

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
public class AvisoRespDto {
    private Long id;
    private String titulo;
    private String descricao;
    private Long ordem;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    private List<AvisoArquivoDto> arquivos;
    private Boolean publicado;
}
