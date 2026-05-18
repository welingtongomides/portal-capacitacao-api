package br.gov.rj.pcapacitacao.model.dto.paginaaula;

import java.util.List;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoReqDto;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BlocoPaginaAulaReqDto {

    private Long id;
    private String titulo;
    private String descricao;
    @NotNull
    private Integer ordenacao;

    @Builder.Default
    private Boolean publicado = false;
    @Builder.Default
    private Boolean exibirNaPagina = false;

    @NotBlank
    private TipoConteudoEnum tipo;
    private List<ArquivoReqDto> arquivos;
}
