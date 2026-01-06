package br.gov.rj.pcapacitacao.model.dto.inscricao;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AnaliseInscricaoReqDto {
    @NotNull
    private List<ItemAnaliseInscricaoReqDto> itens;
}
