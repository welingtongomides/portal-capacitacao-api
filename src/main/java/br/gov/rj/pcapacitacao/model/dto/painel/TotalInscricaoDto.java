package br.gov.rj.pcapacitacao.model.dto.painel;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TotalInscricaoDto {
    private String tipo;
    private Integer total;

}
