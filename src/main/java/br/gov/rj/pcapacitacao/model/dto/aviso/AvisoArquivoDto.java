package br.gov.rj.pcapacitacao.model.dto.aviso;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AvisoArquivoDto {
    private Long idAvisoArquivo;
    private ArquivoRespDto arquivo;
    private String flAtivo;
}
