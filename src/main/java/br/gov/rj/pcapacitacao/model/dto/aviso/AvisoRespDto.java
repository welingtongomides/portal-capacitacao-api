package br.gov.rj.pcapacitacao.model.dto.aviso;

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
