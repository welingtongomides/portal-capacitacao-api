package br.gov.rj.pcapacitacao.model.dto.paginaaula;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginaAulaDto {

    private Long id;
    private Long idAula;
    private String titulo;
    private Boolean publicado;
    private Integer ordenacao;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
}
