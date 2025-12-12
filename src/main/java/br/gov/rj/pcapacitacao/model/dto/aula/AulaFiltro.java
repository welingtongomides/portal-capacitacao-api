package br.gov.rj.pcapacitacao.model.dto.aula;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AulaFiltro {

    private Integer pageNumber;
    private Integer pageSize;
}
