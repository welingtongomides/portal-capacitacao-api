package br.gov.rj.pcapacitacao.model.dto.modulo;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloRespDto {
	
	private Long id;
	private Long idCurso;
    private String titulo;
    private String descricaoModulo;
    private String local;
    private String outrasInformacoes;
    private Boolean publicado;
    private List<ModuloLinksRespDto> linksConteudo;
    private List<ModuloLinksRespDto> linksMaterialApoio;
    private List<ModuloConteudoRespDto> conteudos;

}
