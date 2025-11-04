package br.gov.rj.pcapacitacao.model.dto.arquivo;

import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ArquivoReqDto {

    @NotNull
    private Long id;

}
