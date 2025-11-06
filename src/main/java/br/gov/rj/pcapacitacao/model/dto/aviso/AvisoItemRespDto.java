package br.gov.rj.pcapacitacao.model.dto.aviso;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AvisoItemRespDto {
    private Long idAviso;
    private String titulo;
    private Long ordem;
    private Boolean publicado = Boolean.FALSE;
}
