package br.gov.rj.pcapacitacao.model.dto.paginaaula;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BlocoPaginaAulaRespDto {

    private Long id;
    private String titulo;
    private String descricao;
    private Integer ordenacao;
    private TipoConteudoEnum tipo;
    private Boolean exibirTitulo;
    private List<ArquivoRespDto> arquivos;
    private Boolean publicado;
    private Boolean exibirNaPagina;
}
