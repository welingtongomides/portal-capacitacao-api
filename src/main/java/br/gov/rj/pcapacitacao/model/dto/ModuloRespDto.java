package br.gov.rj.pcapacitacao.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloRespDto {
	
	private Long idModulo;
    private String titulo;
    private String descricaoModulo;
    private String local;
    private String outrasInformacoes;
    private String publicado;

}
