package br.gov.rj.pcapacitacao.model.dto.aula;

import java.time.LocalDate;
import java.util.List;

import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksReqDto;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AulaReqDto {
	
	private Long id;

    @NotNull
    private Long idModulo;
    private String titulo;
    private String horarioInicio;
    private String horarioFim;
    private LocalDate dataInicio;
    private String descricao;
    private Integer ordenacao;
    @NotNull
    private Boolean publicado;
    private List<AulaConteudoReqDto> conteudos;
    private List<AulaLinksReqDto> linksVideosExterno;


}
