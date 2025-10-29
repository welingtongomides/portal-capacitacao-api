package br.gov.rj.pcapacitacao.model.dto.quemsomos;

import java.util.List;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoReqDto;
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
    
    private Long idQuemSomos;
    
    private String titulo;
    
    private String descricao;
    
    private Integer ordenacao;
    
    private String tipo;
    
    private List<ArquivoReqDto> arquivos;
    
}