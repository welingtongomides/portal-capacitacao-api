package br.gov.rj.pcapacitacao.model.dto.avaliacao;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AvalicaoesFiltroDto {

    @NotNull
    @Min(1)
    private Integer pageNumber = 1;

    @NotNull
    @Max(100)
    private Integer pageSize = 10;
}
