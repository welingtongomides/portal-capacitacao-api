package br.gov.rj.pcapacitacao.model.dto.modulo;

import br.gov.rj.pcapacitacao.model.entity.ModuloConteudoEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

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
