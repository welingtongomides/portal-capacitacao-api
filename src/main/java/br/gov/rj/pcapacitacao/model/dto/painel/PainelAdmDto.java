package br.gov.rj.pcapacitacao.model.dto.painel;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PainelAdmDto {
    private List<TotalInscricaoDto> totalInscricao;
}
