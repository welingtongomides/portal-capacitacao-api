package br.gov.rj.pcapacitacao.model.dto.modulo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuloReqDto {
	
	private Long id;
    @NotNull
    private Long idCurso;
    @NotBlank
    private String titulo;
    @NotBlank
    private String descricaoModulo;
    private String outrasInformacoes;
    @NotNull
    private Boolean publicado;
    private List<ModuloLinksReqDto> linksConteudo;
    private List<ModuloLinksReqDto> linksMaterialApoio;
    private List<ModuloConteudoReqDto> conteudos;

}
