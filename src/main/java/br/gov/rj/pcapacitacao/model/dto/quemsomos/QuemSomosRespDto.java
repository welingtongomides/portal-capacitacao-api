package br.gov.rj.pcapacitacao.model.dto.quemsomos;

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
public class QuemSomosRespDto {

    private Long id;
    private String titulo;
    private String descricao;
    private Boolean publicado;
    private Integer ordenacao;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    private Boolean exibirNaPagina;
    private List<BlocoQuemSomosRespDto> blocos;

}