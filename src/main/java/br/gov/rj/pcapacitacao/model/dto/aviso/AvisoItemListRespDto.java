package br.gov.rj.pcapacitacao.model.dto.aviso;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AvisoItemListRespDto {
    private Long id;
    private String titulo;
    private String descricao;
    private Long idArquivo;
    private String nomeArquivo;
}
