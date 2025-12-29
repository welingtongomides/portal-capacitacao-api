package br.gov.rj.pcapacitacao.model.dto.inscricao;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AndamentoItemRespDto {
    private Long idAndamento;
    private Long idTurma;
    private Long idAula;
    private Long idModulo;
    private Long idInscricao;
}
