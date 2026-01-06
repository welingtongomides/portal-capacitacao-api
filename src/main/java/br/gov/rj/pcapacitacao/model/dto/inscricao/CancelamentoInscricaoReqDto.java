package br.gov.rj.pcapacitacao.model.dto.inscricao;

import br.gov.rj.pcapacitacao.model.enums.MotivoCancelamentoEnum;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CancelamentoInscricaoReqDto {
    @NotNull
    private Long id;
    @NotNull
    private MotivoCancelamentoEnum motivoCancelamento;
}
