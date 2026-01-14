package br.gov.rj.pcapacitacao.model.dto.curso;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CursoContaRespDto {

    private Long idConta;
    private String nomeUsuario;

}
