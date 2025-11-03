package br.gov.rj.pcapacitacao.model.dto.quemsomos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuemSomosDto {

    private Long id;
    private String titulo;
    private Boolean publicado;
    private Integer ordenacao;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

}