package br.gov.rj.pcapacitacao.model.dto.quemsomos;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuemSomosReqDto {

    private Boolean publicado;
    private Integer ordenacao;
    private String titulo;
    private Integer descricao;
    private List<BlocoQuemSomosReqDto> blocos;
    
}