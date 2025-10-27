package br.gov.rj.pcapacitacao.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloConteudoRespDto {
	
	private Long idModuloConteudo;
    private Integer tipoConteudo;
    private String nomeLink;
    private String urlConteudo;

    private ModuloRespDto modulo;   // informações do módulo
    private ArquivoRespDto arquivo; // informações do arquivo (opcional)

}
