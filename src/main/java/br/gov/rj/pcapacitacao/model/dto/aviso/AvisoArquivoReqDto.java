package br.gov.rj.pcapacitacao.model.dto.aviso;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AvisoArquivoReqDto {
    private Long idAvisoArquivo;
    private ArquivoRespDto arquivo;
    @NotNull
    private String flAtivo;
}
