package br.gov.rj.pcapacitacao.model.dto.inscricao.progresso;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProgressoModuloLinks {
    private String nomeLink;
    private String urlLink;
}