package br.gov.rj.pcapacitacao.model.dto.inscricao;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RegistrarAvaliacaoReqDto {
    @NotNull
    private Long idInscricao;
    @NotNull
    private Long idAvaliacao;
    @NotEmpty
    private List<RegistrarAvaliacaoQuestaoReqDto> respostas;
}
