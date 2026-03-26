package br.gov.rj.pcapacitacao.model.dto.modulo;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloReqDto {
	
	private Long id;
    @NotNull
    private Long idCurso;
    private Integer ordenacao;
    @NotBlank
    private String titulo;
    @NotBlank
    private String descricaoModulo;
    private String outrasInformacoes;
    @NotNull
    private Boolean publicado;
    private List<ModuloLinksReqDto> linksConteudo;
    private List<ModuloLinksReqDto> linksVideosExterno;
    private List<ModuloLinksReqDto> linksMaterialApoio;
    private List<ModuloConteudoReqDto> conteudos;

}
