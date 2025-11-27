package br.gov.rj.pcapacitacao.model.dto.modulo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloConteudoReqDto {
	
	private Long idModuloConteudo;   // opcional em criação, obrigatório em update
    private Long idModulo;           // referência ao módulo
    private Long idArquivo;          // referência ao arquivo (opcional)
    private Integer tipoConteudo;    // 1 - Conteúdo, 2 - Imagem, 3 - Material de apoio, 4 - Link
    private String nomeLink;         // nome curto do link
    private String urlConteudo;      // URL completa do conteúdo

}
