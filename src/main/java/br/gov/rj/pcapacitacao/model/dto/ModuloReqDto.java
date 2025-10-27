package br.gov.rj.pcapacitacao.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloReqDto {
	
	private Long idModulo;         
    private Long idCurso;           
    private String titulo;
    private String descricaoModulo; 
    private String local;
    private String outrasInformacoes;
    private Boolean publicado;   

}
