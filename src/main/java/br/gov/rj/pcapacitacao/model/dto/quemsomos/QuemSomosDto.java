package br.gov.rj.pcapacitacao.model.dto.quemsomos;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuemSomosDto {

    private Long id;
    
    private String titulo;
    
    private Boolean publicado;
    
    private Integer ordenacao;
    
    private LocalDate dataCriacao;
    
    private LocalDate dataAtualizacao;
    
}