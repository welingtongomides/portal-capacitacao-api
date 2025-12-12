package br.gov.rj.pcapacitacao.model.dto.aula;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoAulaEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoModuloEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AulaConteudoRespDto {

    private Long id;
    private TipoConteudoAulaEnum tipoConteudoAula;
    private ArquivoRespDto arquivo;

}