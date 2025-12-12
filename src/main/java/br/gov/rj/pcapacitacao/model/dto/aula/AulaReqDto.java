package br.gov.rj.pcapacitacao.model.dto.aula;

import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloConteudoReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloLinksReqDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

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
    @NotNull
    private Boolean publicado;
    private List<AulaConteudoReqDto> conteudos;

}
