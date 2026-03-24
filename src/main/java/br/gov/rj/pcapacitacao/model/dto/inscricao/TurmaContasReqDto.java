package br.gov.rj.pcapacitacao.model.dto.inscricao;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TurmaContasReqDto {
    @NotNull
    private Integer quantInscricao;
    @NotEmpty(message = "Lista de contas não informada.")
    private List<ContaTurmaReqDto> contas;
}
