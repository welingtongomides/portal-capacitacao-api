package br.gov.rj.pcapacitacao.model.dto.modulo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ModuloFiltroDto {
    private Integer pageNumber;
    private Integer pageSize;
}
