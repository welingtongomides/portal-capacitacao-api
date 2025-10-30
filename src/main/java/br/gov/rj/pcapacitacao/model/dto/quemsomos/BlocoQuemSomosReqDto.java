package br.gov.rj.pcapacitacao.model.dto.quemsomos;

import java.util.List;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoReqDto;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoEnum;
import br.gov.rj.pcapacitacao.model.enums.ValidacaoTipoEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BlocoQuemSomosReqDto {

    private Long id;

    private String titulo;

    private String descricao;

    @NotNull
    private Integer ordenacao;

    @NotBlank
    @ValidacaoTipoEnum(TipoConteudoEnum.class)
    private TipoConteudoEnum tipo;
    
    private List<ArquivoReqDto> arquivos;
    
}