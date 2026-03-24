package br.gov.rj.pcapacitacao.model.dto.curso;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MeusCertificadosReqDto {
    @NotNull
    private Long idConta;
    private Long idCurso;
}
