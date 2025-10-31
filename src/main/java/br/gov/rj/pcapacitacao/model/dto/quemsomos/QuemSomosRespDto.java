package br.gov.rj.pcapacitacao.model.dto.quemsomos;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuemSomosRespDto {

    private Long id;
    private String titulo;
    private String descricao;
    private Boolean publicado;
    private Integer ordenacao;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    private List<BlocoQuemSomosRespDto> blocos;
    
}