package br.gov.rj.pcapacitacao.model.dto.quemsomos;

import java.util.List;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoReqDto;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoEnum;
import br.gov.rj.pcapacitacao.model.enums.ValidacaoTipoEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BlocoQuemSomosReqDto {

    private String titulo;
    private String descricao;
    private Integer ordenacao;

    @ValidacaoTipoEnum(TipoConteudoEnum.class)
    private String tipoConteudo;
    
    private List<ArquivoReqDto> arquivos;
    
}