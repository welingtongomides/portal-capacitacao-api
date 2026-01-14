package br.gov.rj.pcapacitacao.model.dto.painel;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PainelAdmDto {
    private List<TotalInscricaoDto> totalInscricao;
}
