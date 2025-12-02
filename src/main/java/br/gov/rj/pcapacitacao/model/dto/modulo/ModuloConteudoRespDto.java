package br.gov.rj.pcapacitacao.model.dto.modulo;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoModuloEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ModuloConteudoRespDto {

    private Long id;
    private TipoConteudoModuloEnum tipoConteudoModulo;
    private ArquivoRespDto arquivo;

}