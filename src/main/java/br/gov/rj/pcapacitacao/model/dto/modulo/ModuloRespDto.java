package br.gov.rj.pcapacitacao.model.dto.modulo;

import java.util.List;

import br.gov.rj.pcapacitacao.model.dto.aula.AulaRespDto;
import br.gov.rj.pcapacitacao.model.dto.avaliacao.AvaliacaoRespDto;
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
    private Integer ordenacao;
    private String descricaoModulo;
    private String local;
    private String outrasInformacoes;
    private Boolean publicado;
    private List<ModuloLinksRespDto> linksConteudo;
    private List<ModuloLinksRespDto> linksMaterialApoio;
    private List<ModuloLinksRespDto> linksVideosExterno;
    private List<ModuloConteudoRespDto> conteudos;
    private List<AulaRespDto> aulas;
    private List<AvaliacaoRespDto> avaliacoes;
}
