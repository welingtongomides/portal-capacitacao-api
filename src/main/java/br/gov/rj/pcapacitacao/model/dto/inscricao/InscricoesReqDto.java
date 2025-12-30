package br.gov.rj.pcapacitacao.model.dto.inscricao;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InscricoesReqDto {
    @NotEmpty
    private List<ContaTurmaReqDto> contaTurmaList;
}
