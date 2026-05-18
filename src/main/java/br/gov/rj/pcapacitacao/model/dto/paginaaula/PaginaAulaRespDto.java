package br.gov.rj.pcapacitacao.model.dto.paginaaula;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PaginaAulaRespDto {

    private Long id;
    private Long idAula;
    private String titulo;
    private String descricao;
    private Boolean publicado;
    private Boolean apresentarNoMenu;
    private Integer ordenacao;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    private Boolean exibirNaPagina;
    private List<BlocoPaginaAulaRespDto> blocos;
}
